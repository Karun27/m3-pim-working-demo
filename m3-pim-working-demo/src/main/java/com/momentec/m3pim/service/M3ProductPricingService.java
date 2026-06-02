package com.momentec.m3pim.service;

import com.momentec.m3pim.entity.*;
import com.momentec.m3pim.model.*;
import com.momentec.m3pim.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.Instant;
import java.util.List;

@Service
public class M3ProductPricingService {

    private final BatchRepository batchRepository;
    private final InboundProductRepository productRepository;
    private final InboundPriceRepository priceRepository;
    private final InboundErrorRepository errorRepository;
    private final BatchProcessorService batchProcessor;

    public M3ProductPricingService(
            BatchRepository batchRepository,
            InboundProductRepository productRepository,
            InboundPriceRepository priceRepository,
            InboundErrorRepository errorRepository,
            BatchProcessorService batchProcessor
    ) {
        this.batchRepository = batchRepository;
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
        this.errorRepository = errorRepository;
        this.batchProcessor = batchProcessor;
    }

    @Transactional
    public ChunkAcceptedResponse acceptChunk(String batchId, ProductPricingChunkRequest request) {
        BatchEntity batch = batchRepository.findById(batchId).orElse(null);

        if (batch == null) {
            // First chunk for this batchId — auto-create the batch session
            if (request.chunkNumber() != 1) {
                throw new IllegalArgumentException(
                        "Batch '" + batchId + "' does not exist. The first chunk sent must have chunkNumber = 1.");
            }
            batch = new BatchEntity(
                    batchId,
                    request.sourceSystem(),
                    request.loadType(),
                    request.extractDate(),
                    null,
                    null
            );
            batchRepository.save(batch);
        }

        if (!"CREATED".equals(batch.getStatus()) && !"RECEIVING".equals(batch.getStatus())) {
            throw new IllegalStateException(
                    "Batch '" + batchId + "' is no longer accepting chunks. Current status: " + batch.getStatus());
        }

        if (batch.hasReceivedChunk(request.chunkNumber())) {
            throw new IllegalStateException(
                    "Chunk " + request.chunkNumber() + " was already received for batch '" + batchId
                            + "'. Do not resubmit a chunk that returned 202.");
        }

        List<InboundProductEntity> products = new java.util.ArrayList<>();
        if (request.product() != null) {
            for (ProductItemPayload item : request.product()) {
                products.add(mapProduct(batchId, request.chunkNumber(), item));
            }
        }
        productRepository.saveAll(products);

        List<InboundPriceEntity> prices = new java.util.ArrayList<>();
        if (request.pricing() != null) {
            for (PricingPayload p : request.pricing()) {
                prices.add(mapPrice(batchId, request.chunkNumber(), p));
            }
        }
        priceRepository.saveAll(prices);

        int pricingCount = prices.size();

        batch.setStatus("RECEIVING");
        batch.setTotalChunks(request.totalChunks());
        batch.markChunkReceived(request.chunkNumber());
        int productCount = (request.product() != null) ? request.product().size() : 0;
        batch.setReceivedCount(batch.getReceivedCount() + productCount + pricingCount);
        batchRepository.save(batch);

        boolean isLastChunk = batch.getChunksReceived().equals(request.totalChunks());
        String batchStatus = batch.getStatus();
        String message = "Chunk " + request.chunkNumber() + " of " + request.totalChunks() + " accepted.";

        if (isLastChunk) {
            batch.setStatus("QUEUED_FOR_PROCESSING");
            batch.setSubmittedAt(Instant.now());
            batchRepository.save(batch);
            batchStatus = "QUEUED_FOR_PROCESSING";
            message += " All chunks received — processing started automatically.";

            // Defer async trigger until AFTER this transaction commits.
            // Without this, the worker thread starts before the batch row is
            // visible in the DB and hits NoSuchElementException on findById.
            final String batchIdToProcess = batchId;
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    batchProcessor.processBatchAsync(batchIdToProcess);
                }
            });
        }

        return new ChunkAcceptedResponse(
                batchId,
                request.chunkNumber(),
                request.totalChunks(),
                "ACCEPTED",
                productCount,
                pricingCount,
                batchStatus,
                message
        );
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
        batchRepository.findById(batchId)
                .orElseThrow(() -> new IllegalArgumentException("Batch not found: " + batchId));

        return errorRepository.findByBatchIdOrderByCreatedAtDesc(batchId)
                .stream()
                .map(e -> new ErrorResponse(
                        e.getRecordIdentifier(),
                        e.getRecordType(),
                        e.getErrorCode(),
                        e.getErrorMessage(),
                        e.getFieldName(),
                        e.getReprocessAllowed(),
                        e.getCreatedAt()
                ))
                .toList();
    }

    private InboundProductEntity mapProduct(String batchId, Integer chunkNumber, ProductItemPayload item) {
        InboundProductEntity e = new InboundProductEntity();
        e.setBatchId(batchId);
        e.setChunkNumber(chunkNumber);
        e.setRecordStatus("RECEIVED");
        e.setExtractBucket(item.extractBucket());
        e.setProductStyle(item.productStyle());
        e.setMmitds(item.mmitds());
        e.setMmfuds(item.mmfuds());
        e.setProductSku(item.productSku());
        e.setProductUpc(item.productUpc());
        e.setProductColorCode(item.productColorCode());
        e.setSkuColor(item.skuColor());
        e.setProductSize(item.productSize());
        e.setBrandCode(item.brandCode());
        e.setBrandDesc(item.brandDesc());
        e.setSbu(item.sbu());
        e.setSbuDesc(item.sbuDesc());
        e.setProductCategory(item.productCategory());
        e.setProductType(item.productType());
        e.setProductTypeDesc(item.productTypeDesc());
        e.setProductGroup(item.productGroup());
        e.setProductGroupDesc(item.productGroupDesc());
        e.setProductItemGroup(item.productItemGroup());
        e.setProductItemGroupDesc(item.productItemGroupDesc());
        e.setProductGenderCode(item.productGenderCode());
        e.setProductCurrentStatusCd(item.productCurrentStatusCd());
        e.setProductVolume(item.productVolume());
        e.setProductNetWeight(item.productNetWeight());
        e.setProductBoxSizeNumber(item.productBoxSizeNumber());
        e.setProductCaseQuantity(item.productCaseQuantity());
        e.setProductDiscountGroup(item.productDiscountGroup());
        e.setProductTaxCode(item.productTaxCode());
        e.setProductWebExclude(item.productWebExclude());
        e.setProductCountryOfOrigin(item.productCountryOfOrigin());
        e.setProductCurrVintage(item.productCurrVintage());
        e.setProductFirstSaleDate(item.productFirstSaleDate());
        e.setUnitsSold(item.unitsSold());
        e.setBasicColor(item.basicColor());
        e.setPimProductFlag(item.pimProductFlag());
        e.setProductColorLongDesc(item.productColorLongDesc());
        e.setStyleCloseoutDate(item.styleCloseoutDate());
        e.setStyleMmstat(item.styleMmstat());
        e.setSkuCloseoutDate(item.skuCloseoutDate());
        return e;
    }

    private InboundPriceEntity mapPrice(String batchId, Integer chunkNumber, PricingPayload p) {
        InboundPriceEntity e = new InboundPriceEntity();
        e.setBatchId(batchId);
        e.setChunkNumber(chunkNumber);
        e.setRecordStatus("RECEIVED");
        e.setPriceItemNumber(p.priceItemNumber());
        e.setProductStyle(p.productStyle());
        e.setProductColorCode(p.productColorCode());
        e.setSkuColor(p.skuColor());
        e.setProductSize(p.productSize());
        e.setLevel(p.level());
        e.setBeginEffDt(p.beginEffDt());
        e.setEndEffDate(p.endEffDate());
        e.setPriceList(p.priceList());
        e.setPriceListName(p.priceListName());
        e.setPriceListDesc(p.priceListDesc());
        e.setSalesPriceUsd(p.salesPriceUsd());
        e.setMsrpUsd(p.msrpUsd());
        e.setSalesPriceCad(p.salesPriceCad());
        e.setMsrpCad(p.msrpCad());
        e.setLatestPrice(p.latestPrice());
        e.setMsrpSkuUsd(p.msrpSkuUsd());
        e.setMsrpSkuCad(p.msrpSkuCad());
        return e;
    }
}
