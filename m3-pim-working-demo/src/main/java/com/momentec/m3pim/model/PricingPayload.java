package com.momentec.m3pim.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PricingPayload(
        @JsonProperty("PRICE_ITEM_NUMBER") @NotBlank String priceItemNumber,
        @JsonProperty("Product_Style") String productStyle,
        @JsonProperty("Product_Color_Code") String productColorCode,
        @JsonProperty("SKU_COLOR") String skuColor,
        @JsonProperty("Product_Size") String productSize,
        @JsonProperty("LEVEL") String level,
        @JsonProperty("BEGIN_EFF_DT") LocalDate beginEffDt,
        @JsonProperty("END_EFF_DATE") LocalDate endEffDate,
        @JsonProperty("PRICE_LIST") String priceList,
        @JsonProperty("PRICE_LIST_NAME") String priceListName,
        @JsonProperty("PRICE_LIST_DESC") String priceListDesc,
        @JsonProperty("SALES_PRICE_USD") BigDecimal salesPriceUsd,
        @JsonProperty("MSRP_USD") BigDecimal msrpUsd,
        @JsonProperty("SALES_PRICE_CAD") BigDecimal salesPriceCad,
        @JsonProperty("MSRP_CAD") BigDecimal msrpCad,
        @JsonProperty("LATEST_PRICE") String latestPrice,
        @JsonProperty("MSRP_SKU_USD") BigDecimal msrpSkuUsd,
        @JsonProperty("MSRP_SKU_CAD") BigDecimal msrpSkuCad
) {
}
