package com.momentec.m3pim.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.momentec.m3pim.config.FlexibleLocalDateDeserializer;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Maps directly to M3's product record structure.
 *
 * Key behaviours:
 *  - @JsonIgnoreProperties(ignoreUnknown = true): fields M3 sends that PIM doesn't need
 *    (e.g. product_gtin) are silently ignored rather than causing a 400.
 *  - Date fields use FlexibleLocalDateDeserializer which accepts YYYYMMDD integers,
 *    ISO-8601 strings, and empty strings (treated as null).
 *  - Numeric-coded fields (brand_code, SBU, sku_color, etc.) are declared as String;
 *    Jackson is globally configured to coerce JSON numbers to String (see JacksonConfig).
 *
 * Pricing is a separate top-level array on the chunk request — not nested here.
 * This matches M3's flat data model where products and pricing are distinct datasets.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ProductItemPayload(

        @JsonProperty("extract_bucket")       String extractBucket,
        @JsonProperty("Product_Style")        @NotBlank String productStyle,
        @JsonProperty("MMITDS")               String mmitds,
        @JsonProperty("MMFUDS")               String mmfuds,
        @JsonProperty("product_sku")          @NotBlank String productSku,
        @JsonProperty("product_upc")          String productUpc,
        @JsonProperty("Product_Color_Code")   @NotBlank String productColorCode,
        @JsonProperty("sku_color")            String skuColor,
        @JsonProperty("Product_Size")         @NotBlank String productSize,
        @JsonProperty("brand_code")           String brandCode,
        @JsonProperty("brand_desc")           String brandDesc,
        @JsonProperty("SBU")                  String sbu,
        @JsonProperty("SBU_DESC")             String sbuDesc,
        @JsonProperty("Product_Category")     String productCategory,
        @JsonProperty("product_type")         String productType,
        @JsonProperty("Product_Type_Desc")    String productTypeDesc,
        @JsonProperty("Product_Group")        String productGroup,
        @JsonProperty("Product_Group_Desc")   String productGroupDesc,
        @JsonProperty("Product_Item_Group")   String productItemGroup,
        @JsonProperty("Product_Item_Group_Desc") String productItemGroupDesc,
        @JsonProperty("Product_GenderCode")   String productGenderCode,
        @JsonProperty("Product_CurrentStatusCd") String productCurrentStatusCd,
        @JsonProperty("Product_Volume")       BigDecimal productVolume,
        @JsonProperty("Product_Net_Weight")   BigDecimal productNetWeight,
        @JsonProperty("Product_BoxSizeNumber") String productBoxSizeNumber,
        @JsonProperty("Product_Case_Quantity") Integer productCaseQuantity,
        @JsonProperty("Product_Discount_Group") String productDiscountGroup,
        @JsonProperty("Product_Tax_Code")     String productTaxCode,
        @JsonProperty("Product_Web_Exclude")  String productWebExclude,
        @JsonProperty("Product_CountryofOrigin") String productCountryOfOrigin,
        @JsonProperty("Product_CurrVintage")  String productCurrVintage,

        @JsonProperty("Product_FirstSaleDate")
        @JsonDeserialize(using = FlexibleLocalDateDeserializer.class)
        LocalDate productFirstSaleDate,

        @JsonProperty("UNITS_SOLD")           Integer unitsSold,
        @JsonProperty("basiccolor")           String basicColor,
        @JsonProperty("pim_product_flag")     String pimProductFlag,
        @JsonProperty("product_color_long_desc") String productColorLongDesc,

        @JsonProperty("style_closeout_date")
        @JsonDeserialize(using = FlexibleLocalDateDeserializer.class)
        LocalDate styleCloseoutDate,

        @JsonProperty("STYLE_MMSTAT")         String styleMmstat,

        @JsonProperty("sku_closeout_date")
        @JsonDeserialize(using = FlexibleLocalDateDeserializer.class)
        LocalDate skuCloseoutDate

) {
}
