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
import java.util.*;
import java.util.UUID;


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

        InboundProductEntity product = mapProduct(batchId, 1, request);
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

        InboundPriceEntity price = mapPrice(batchId, 1, request);
        price.setRecordStatus("PROCESSED");
        priceRepository.save(price);

        return Map.of(
                "status", "ACCEPTED",
                "message", "Pricing received successfully",
                "priceItemNumber", request.priceItemNumber(),
                "batchId", batchId
        );
    }

    @Transactional
    public Map<String, Object> upsertProductWithPricing(ProductItemPayload request) {
        String batchId = "DIRECT-PRODUCT-PRICE-" + System.currentTimeMillis();

        InboundProductEntity product = mapProduct(batchId, 1, request);
        product.setRecordStatus("PROCESSED");
        productRepository.save(product);

        int pricingCount = 0;

        if (request.pricing() != null) {
            for (PricingPayload pricingPayload : request.pricing()) {
                InboundPriceEntity price = mapPrice(batchId, 1, pricingPayload);
                price.setRecordStatus("PROCESSED");
                priceRepository.save(price);
                pricingCount++;
            }
        }

        return Map.of(
                "status", "ACCEPTED",
                "message", "Product and pricing received successfully",
                "productSku", request.productSku(),
                "pricingCount", pricingCount,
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