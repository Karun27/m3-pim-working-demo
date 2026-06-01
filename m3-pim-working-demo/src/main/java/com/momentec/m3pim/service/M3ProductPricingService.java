package com.momentec.m3pim.service;

import com.momentec.m3pim.entity.*;
import com.momentec.m3pim.model.*;
import com.momentec.m3pim.repository.*;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class M3ProductPricingService {

    private final BatchRepository batchRepository;
    private final InboundProductRepository productRepository;
    private final InboundPriceRepository priceRepository;
    private final InboundErrorRepository errorRepository;

    public M3ProductPricingService(
            BatchRepository batchRepository,
            InboundProductRepository productRepository,
            InboundPriceRepository priceRepository,
            InboundErrorRepository errorRepository
    ) {
        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
        this.errorRepository = errorRepository;
    }

    @Transactional
    public CreateBatchResponse createBatch(CreateBatchRequest request) {
        String batchId = "M3-PIM-" + request.extractDate().format(DateTimeFormatter.BASIC_ISO_DATE) + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        BatchEntity batch = new BatchEntity(
                batchId,
                request.sourceSystem(),
                request.loadType(),
                request.expectedProductCount(),
                request.expectedPricingCount()
        );

        batchRepository.save(batch);

        return new CreateBatchResponse(
                batchId,
                batch.getStatus(),
                5000,
                "/api/v1/m3/product-pricing/batches/" + batchId + "/chunks",
                "/api/v1/m3/product-pricing/batches/" + batchId + "/submit"
        );
    }

    @Transactional
    public ChunkAcceptedResponse acceptChunk(String batchId, ProductPricingChunkRequest request) {
        BatchEntity batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found: " + batchId));

        if (!"CREATED".equals(batch.getStatus()) && !"RECEIVING".equals(batch.getStatus())) {
            throw new IllegalStateException("Batch is not accepting chunks. Current status: " + batch.getStatus());
        }

        int pricingCount = 0;

        for (ProductItemPayload item : request.items()) {
            InboundProductEntity product = mapProduct(batchId, request.chunkNumber(), item);
            productRepository.save(product);

            if (item.pricing() != null) {
                for (PricingPayload pricePayload : item.pricing()) {
                    InboundPriceEntity price = mapPrice(batchId, request.chunkNumber(), pricePayload);
                    priceRepository.save(price);
                    pricingCount++;
                }
            }
        }

        batch.setStatus("RECEIVING");
        batch.setTotalChunks(request.totalChunks());
        batch.setChunksReceived(batch.getChunksReceived() + 1);
        batch.setReceivedCount(batch.getReceivedCount() + request.items().size() + pricingCount);
        batchRepository.save(batch);

        return new ChunkAcceptedResponse(
                batchId,
                request.chunkNumber(),
                "ACCEPTED",
                request.items().size(),
                pricingCount
        );
    }

    @Transactional
    public SubmitBatchResponse submitBatch(String batchId) {
        BatchEntity batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found: " + batchId));

        if (batch.getChunksReceived() == 0) {
            throw new IllegalStateException("Cannot submit batch without chunks.");
        }

        batch.setStatus("QUEUED_FOR_PROCESSING");
        batch.setSubmittedAt(Instant.now());
        batchRepository.save(batch);

        processBatchAsync(batchId);

        return new SubmitBatchResponse(batchId, "QUEUED_FOR_PROCESSING", "Batch submitted and async processing started.");
    }

    @Async("m3PimExecutor")
    @Transactional
    public void processBatchAsync(String batchId) {
        BatchEntity batch = batchRepository.findById(batchId).orElseThrow();
        batch.setStatus("PROCESSING");
        batch.setStartedAt(Instant.now());
        batchRepository.save(batch);

        int processed = 0;
        int failed = 0;

        List<InboundProductEntity> products = productRepository.findByBatchIdAndRecordStatus(batchId, "RECEIVED");
        for (InboundProductEntity product : products) {
            String error = validateProduct(product);
            if (error == null) {
                product.setRecordStatus("PROCESSED");
                processed++;
            } else {
                product.setRecordStatus("FAILED");
                product.setErrorMessage(error);
                errorRepository.save(new InboundErrorEntity(
                        batchId,
                        product.getChunkNumber(),
                        product.getProductSku(),
                        "PRODUCT",
                        "PRODUCT_VALIDATION_FAILED",
                        error,
                        "product_sku/Product_Style/Product_Color_Code/Product_Size"
                ));
                failed++;
            }
            productRepository.save(product);
        }

        List<InboundPriceEntity> prices = priceRepository.findByBatchIdAndRecordStatus(batchId, "RECEIVED");
        for (InboundPriceEntity price : prices) {
            String error = validatePrice(price);
            if (error == null) {
                price.setRecordStatus("PROCESSED");
                processed++;
            } else {
                price.setRecordStatus("FAILED");
                price.setErrorMessage(error);
                errorRepository.save(new InboundErrorEntity(
                        batchId,
                        price.getChunkNumber(),
                        price.getPriceItemNumber(),
                        "PRICE",
                        "PRICE_VALIDATION_FAILED",
                        error,
                        "SALES_PRICE_USD/MSRP_USD/PRICE_ITEM_NUMBER"
                ));
                failed++;
            }
            priceRepository.save(price);
        }

        batch.setProcessedCount(processed);
        batch.setFailedCount(failed);
        batch.setCompletedAt(Instant.now());
        batch.setStatus(failed > 0 ? "COMPLETED_WITH_ERRORS" : "COMPLETED");
        batchRepository.save(batch);
    }

    @Transactional(readOnly = true)
    public BatchStatusResponse getStatus(String batchId) {
        BatchEntity batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found: " + batchId));

        return new BatchStatusResponse(
                batch.getBatchId(),
                batch.getStatus(),
                batch.getChunksReceived(),
                batch.getTotalChunks(),
                batch.getReceivedCount(),
                batch.getProcessedCount(),
                batch.getFailedCount(),
                batch.getCreatedAt(),
                batch.getSubmittedAt(),
                batch.getStartedAt(),
                batch.getCompletedAt()
        );
    }

    @Transactional(readOnly = true)
    public List<ErrorResponse> getErrors(String batchId) {
        return errorRepository.findByBatchIdOrderByCreatedAtDesc(batchId)
                .stream()
                .map(error -> new ErrorResponse(
                        error.getRecordIdentifier(),
                        error.getRecordType(),
                        error.getErrorCode(),
                        error.getErrorMessage(),
                        error.getFieldName(),
                        error.getReprocessAllowed(),
                        error.getCreatedAt()
                ))
                .toList();
    }

    private String validateProduct(InboundProductEntity product) {
        if (isBlank(product.getProductSku())) return "product_sku is required.";
        if (isBlank(product.getProductStyle())) return "Product_Style is required.";
        if (isBlank(product.getProductColorCode())) return "Product_Color_Code is required.";
        if (isBlank(product.getProductSize())) return "Product_Size is required.";
        return null;
    }

    private String validatePrice(InboundPriceEntity price) {
        if (isBlank(price.getPriceItemNumber())) return "PRICE_ITEM_NUMBER is required.";
        if (price.getSalesPriceUsd() != null && price.getSalesPriceUsd().compareTo(BigDecimal.ZERO) < 0) {
            return "SALES_PRICE_USD cannot be negative.";
        }
        if (price.getMsrpUsd() != null && price.getMsrpUsd().compareTo(BigDecimal.ZERO) < 0) {
            return "MSRP_USD cannot be negative.";
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private InboundProductEntity mapProduct(String batchId, Integer chunkNumber, ProductItemPayload item) {
        InboundProductEntity entity = new InboundProductEntity();
        entity.setBatchId(batchId);
        entity.setChunkNumber(chunkNumber);
        entity.setRecordStatus("RECEIVED");
        entity.setExtractBucket(item.extractBucket());
        entity.setProductStyle(item.productStyle());
        entity.setMmitds(item.mmitds());
        entity.setMmfuds(item.mmfuds());
        entity.setProductSku(item.productSku());
        entity.setProductUpc(item.productUpc());
        entity.setProductColorCode(item.productColorCode());
        entity.setSkuColor(item.skuColor());
        entity.setProductSize(item.productSize());
        entity.setBrandCode(item.brandCode());
        entity.setBrandDesc(item.brandDesc());
        entity.setSbu(item.sbu());
        entity.setSbuDesc(item.sbuDesc());
        entity.setProductCategory(item.productCategory());
        entity.setProductType(item.productType());
        entity.setProductTypeDesc(item.productTypeDesc());
        entity.setProductGroup(item.productGroup());
        entity.setProductGroupDesc(item.productGroupDesc());
        entity.setProductItemGroup(item.productItemGroup());
        entity.setProductItemGroupDesc(item.productItemGroupDesc());
        entity.setProductGenderCode(item.productGenderCode());
        entity.setProductCurrentStatusCd(item.productCurrentStatusCd());
        entity.setProductVolume(item.productVolume());
        entity.setProductNetWeight(item.productNetWeight());
        entity.setProductBoxSizeNumber(item.productBoxSizeNumber());
        entity.setProductCaseQuantity(item.productCaseQuantity());
        entity.setProductDiscountGroup(item.productDiscountGroup());
        entity.setProductTaxCode(item.productTaxCode());
        entity.setProductWebExclude(item.productWebExclude());
        entity.setProductCountryOfOrigin(item.productCountryOfOrigin());
        entity.setProductCurrVintage(item.productCurrVintage());
        entity.setProductFirstSaleDate(item.productFirstSaleDate());
        entity.setUnitsSold(item.unitsSold());
        entity.setBasicColor(item.basicColor());
        entity.setPimProductFlag(item.pimProductFlag());
        entity.setProductColorLongDesc(item.productColorLongDesc());
        entity.setStyleCloseoutDate(item.styleCloseoutDate());
        entity.setStyleMmstat(item.styleMmstat());
        entity.setSkuCloseoutDate(item.skuCloseoutDate());
        return entity;
    }

    private InboundPriceEntity mapPrice(String batchId, Integer chunkNumber, PricingPayload payload) {
        InboundPriceEntity entity = new InboundPriceEntity();
        entity.setBatchId(batchId);
        entity.setChunkNumber(chunkNumber);
        entity.setRecordStatus("RECEIVED");
        entity.setPriceItemNumber(payload.priceItemNumber());
        entity.setProductStyle(payload.productStyle());
        entity.setProductColorCode(payload.productColorCode());
        entity.setSkuColor(payload.skuColor());
        entity.setProductSize(payload.productSize());
        entity.setLevel(payload.level());
        entity.setBeginEffDt(payload.beginEffDt());
        entity.setEndEffDate(payload.endEffDate());
        entity.setPriceList(payload.priceList());
        entity.setPriceListName(payload.priceListName());
        entity.setPriceListDesc(payload.priceListDesc());
        entity.setSalesPriceUsd(payload.salesPriceUsd());
        entity.setMsrpUsd(payload.msrpUsd());
        entity.setSalesPriceCad(payload.salesPriceCad());
        entity.setMsrpCad(payload.msrpCad());
        entity.setLatestPrice(payload.latestPrice());
        entity.setMsrpSkuUsd(payload.msrpSkuUsd());
        entity.setMsrpSkuCad(payload.msrpSkuCad());
        return entity;
    }
}
