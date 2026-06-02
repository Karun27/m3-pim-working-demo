package com.momentec.m3pim.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.momentec.m3pim.config.FlexibleLocalDateDeserializer;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Maps directly to M3's pricing record structure.
 *
 * M3 sends BEGIN_EFF_DT and END_EFF_DATE as YYYYMMDD integers (e.g. 20250929).
 * FlexibleLocalDateDeserializer handles those alongside ISO strings and empty strings.
 *
 * Numeric-coded string fields (Product_Style, SKU_COLOR, LATEST_PRICE) are handled
 * by the global Jackson coercion config in JacksonConfig.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record PricingPayload(

        @JsonProperty("PRICE_ITEM_NUMBER")  @NotBlank String priceItemNumber,
        @JsonProperty("Product_Style")      String productStyle,
        @JsonProperty("Product_Color_Code") String productColorCode,
        @JsonProperty("SKU_COLOR")          String skuColor,
        @JsonProperty("Product_Size")       String productSize,
        @JsonProperty("LEVEL")              String level,

        @JsonProperty("BEGIN_EFF_DT")
        @JsonDeserialize(using = FlexibleLocalDateDeserializer.class)
        LocalDate beginEffDt,

        @JsonProperty("END_EFF_DATE")
        @JsonDeserialize(using = FlexibleLocalDateDeserializer.class)
        LocalDate endEffDate,

        @JsonProperty("PRICE_LIST")         String priceList,
        @JsonProperty("PRICE_LIST_NAME")    String priceListName,
        @JsonProperty("PRICE_LIST_DESC")    String priceListDesc,
        @JsonProperty("SALES_PRICE_USD")    BigDecimal salesPriceUsd,
        @JsonProperty("MSRP_USD")           BigDecimal msrpUsd,
        @JsonProperty("SALES_PRICE_CAD")    BigDecimal salesPriceCad,
        @JsonProperty("MSRP_CAD")           BigDecimal msrpCad,
        @JsonProperty("LATEST_PRICE")       String latestPrice,
        @JsonProperty("MSRP_SKU_USD")       BigDecimal msrpSkuUsd,
        @JsonProperty("MSRP_SKU_CAD")       BigDecimal msrpSkuCad

) {
}
