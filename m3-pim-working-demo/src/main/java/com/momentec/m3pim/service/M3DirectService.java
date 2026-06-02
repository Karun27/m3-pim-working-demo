package com.momentec.m3pim.service;

import com.momentec.m3pim.entity.*;
import com.momentec.m3pim.model.*;
import com.momentec.m3pim.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class M3DirectService {

    private final InboundProductRepository productRepository;
    private final InboundPriceRepository priceRepository;

    public M3DirectService(
            InboundProductRepository productRepository,
            InboundPriceRepository priceRepository
    ) {
        this.productRepository = productRepository;
        this.priceRepository = priceRepository;
    }

    @Transactional
    public Map<String, Object> upsertProduct(ProductItemPayload request) {
        String batchId = "DIRECT-PRODUCT-" + System.currentTimeMillis();

        InboundProductEntity product = mapProduct(batchId, request);
        product.setRecordStatus("PROCESSED");
        productRepository.save(product);

        return Map.of(
                "status", "ACCEPTED",
                "message", "Product received successfully",
                "productSku", request.productSku(),
                "batchId", batchId
        );
    }

    @Transactional
    public Map<String, Object> upsertPricing(PricingPayload request) {
        String batchId = "DIRECT-PRICE-" + System.currentTimeMillis();

        InboundPriceEntity price = mapPrice(batchId, request);
        price.setRecordStatus("PROCESSED");
        priceRepository.save(price);

        return Map.of(
                "status", "ACCEPTED",
                "message", "Pricing received successfully",
                "priceItemNumber", request.priceItemNumber(),
                "batchId", batchId
        );
    }

    /**
     * Pricing is no longer nested inside ProductItemPayload — it is a separate
     * top-level array on the chunk request. This endpoint accepts a product only;
     * use /pricing to submit pricing records individually via the direct API.
     */
    @Transactional
    public Map<String, Object> upsertProductWithPricing(ProductItemPayload request) {
        String batchId = "DIRECT-PRODUCT-" + System.currentTimeMillis();

        InboundProductEntity product = mapProduct(batchId, request);
        product.setRecordStatus("PROCESSED");
        productRepository.save(product);

        return Map.of(
                "status", "ACCEPTED",
                "message", "Product received successfully",
                "productSku", request.productSku(),
                "batchId", batchId
        );
    }

    @Transactional(readOnly = true)
    public InboundProductEntity getProduct(String productSku) {
        return productRepository.findTopByProductSkuOrderByIdDesc(productSku)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productSku));
    }

    @Transactional(readOnly = true)
    public InboundPriceEntity getPricing(String priceItemNumber) {
        return priceRepository.findTopByPriceItemNumberOrderByIdDesc(priceItemNumber)
                .orElseThrow(() -> new IllegalArgumentException("Pricing not found: " + priceItemNumber));
    }

    private InboundProductEntity mapProduct(String batchId, ProductItemPayload item) {
        InboundProductEntity e = new InboundProductEntity();
        e.setBatchId(batchId);
        e.setChunkNumber(1);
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

    private InboundPriceEntity mapPrice(String batchId, PricingPayload p) {
        InboundPriceEntity e = new InboundPriceEntity();
        e.setBatchId(batchId);
        e.setChunkNumber(1);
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
