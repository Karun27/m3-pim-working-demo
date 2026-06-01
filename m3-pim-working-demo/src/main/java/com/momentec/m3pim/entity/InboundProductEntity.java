package com.momentec.m3pim.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "M3_INBOUND_PRODUCT")
public class InboundProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchId;
    private Integer chunkNumber;
    private String recordStatus;
    private String errorMessage;

    private String extractBucket;
    private String productStyle;
    private String mmitds;
    private String mmfuds;
    private String productSku;
    private String productUpc;
    private String productColorCode;
    private String skuColor;
    private String productSize;
    private String brandCode;
    private String brandDesc;
    private String sbu;
    private String sbuDesc;
    private String productCategory;
    private String productType;
    private String productTypeDesc;
    private String productGroup;
    private String productGroupDesc;
    private String productItemGroup;
    private String productItemGroupDesc;
    private String productGenderCode;
    private String productCurrentStatusCd;
    private BigDecimal productVolume;
    private BigDecimal productNetWeight;
    private String productBoxSizeNumber;
    private Integer productCaseQuantity;
    private String productDiscountGroup;
    private String productTaxCode;
    private String productWebExclude;
    private String productCountryOfOrigin;
    private String productCurrVintage;
    private LocalDate productFirstSaleDate;
    private Integer unitsSold;
    private String basicColor;
    private String pimProductFlag;
    private String productColorLongDesc;
    private LocalDate styleCloseoutDate;
    private String styleMmstat;
    private LocalDate skuCloseoutDate;

    public Long getId() { return id; }
    public String getBatchId() { return batchId; }
    public void setBatchId(String batchId) { this.batchId = batchId; }
    public Integer getChunkNumber() { return chunkNumber; }
    public void setChunkNumber(Integer chunkNumber) { this.chunkNumber = chunkNumber; }
    public String getRecordStatus() { return recordStatus; }
    public void setRecordStatus(String recordStatus) { this.recordStatus = recordStatus; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public String getExtractBucket() { return extractBucket; }
    public void setExtractBucket(String extractBucket) { this.extractBucket = extractBucket; }
    public String getProductStyle() { return productStyle; }
    public void setProductStyle(String productStyle) { this.productStyle = productStyle; }
    public String getMmitds() { return mmitds; }
    public void setMmitds(String mmitds) { this.mmitds = mmitds; }
    public String getMmfuds() { return mmfuds; }
    public void setMmfuds(String mmfuds) { this.mmfuds = mmfuds; }
    public String getProductSku() { return productSku; }
    public void setProductSku(String productSku) { this.productSku = productSku; }
    public String getProductUpc() { return productUpc; }
    public void setProductUpc(String productUpc) { this.productUpc = productUpc; }
    public String getProductColorCode() { return productColorCode; }
    public void setProductColorCode(String productColorCode) { this.productColorCode = productColorCode; }
    public String getSkuColor() { return skuColor; }
    public void setSkuColor(String skuColor) { this.skuColor = skuColor; }
    public String getProductSize() { return productSize; }
    public void setProductSize(String productSize) { this.productSize = productSize; }
    public String getBrandCode() { return brandCode; }
    public void setBrandCode(String brandCode) { this.brandCode = brandCode; }
    public String getBrandDesc() { return brandDesc; }
    public void setBrandDesc(String brandDesc) { this.brandDesc = brandDesc; }
    public String getSbu() { return sbu; }
    public void setSbu(String sbu) { this.sbu = sbu; }
    public String getSbuDesc() { return sbuDesc; }
    public void setSbuDesc(String sbuDesc) { this.sbuDesc = sbuDesc; }
    public String getProductCategory() { return productCategory; }
    public void setProductCategory(String productCategory) { this.productCategory = productCategory; }
    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }
    public String getProductTypeDesc() { return productTypeDesc; }
    public void setProductTypeDesc(String productTypeDesc) { this.productTypeDesc = productTypeDesc; }
    public String getProductGroup() { return productGroup; }
    public void setProductGroup(String productGroup) { this.productGroup = productGroup; }
    public String getProductGroupDesc() { return productGroupDesc; }
    public void setProductGroupDesc(String productGroupDesc) { this.productGroupDesc = productGroupDesc; }
    public String getProductItemGroup() { return productItemGroup; }
    public void setProductItemGroup(String productItemGroup) { this.productItemGroup = productItemGroup; }
    public String getProductItemGroupDesc() { return productItemGroupDesc; }
    public void setProductItemGroupDesc(String productItemGroupDesc) { this.productItemGroupDesc = productItemGroupDesc; }
    public String getProductGenderCode() { return productGenderCode; }
    public void setProductGenderCode(String productGenderCode) { this.productGenderCode = productGenderCode; }
    public String getProductCurrentStatusCd() { return productCurrentStatusCd; }
    public void setProductCurrentStatusCd(String productCurrentStatusCd) { this.productCurrentStatusCd = productCurrentStatusCd; }
    public BigDecimal getProductVolume() { return productVolume; }
    public void setProductVolume(BigDecimal productVolume) { this.productVolume = productVolume; }
    public BigDecimal getProductNetWeight() { return productNetWeight; }
    public void setProductNetWeight(BigDecimal productNetWeight) { this.productNetWeight = productNetWeight; }
    public String getProductBoxSizeNumber() { return productBoxSizeNumber; }
    public void setProductBoxSizeNumber(String productBoxSizeNumber) { this.productBoxSizeNumber = productBoxSizeNumber; }
    public Integer getProductCaseQuantity() { return productCaseQuantity; }
    public void setProductCaseQuantity(Integer productCaseQuantity) { this.productCaseQuantity = productCaseQuantity; }
    public String getProductDiscountGroup() { return productDiscountGroup; }
    public void setProductDiscountGroup(String productDiscountGroup) { this.productDiscountGroup = productDiscountGroup; }
    public String getProductTaxCode() { return productTaxCode; }
    public void setProductTaxCode(String productTaxCode) { this.productTaxCode = productTaxCode; }
    public String getProductWebExclude() { return productWebExclude; }
    public void setProductWebExclude(String productWebExclude) { this.productWebExclude = productWebExclude; }
    public String getProductCountryOfOrigin() { return productCountryOfOrigin; }
    public void setProductCountryOfOrigin(String productCountryOfOrigin) { this.productCountryOfOrigin = productCountryOfOrigin; }
    public String getProductCurrVintage() { return productCurrVintage; }
    public void setProductCurrVintage(String productCurrVintage) { this.productCurrVintage = productCurrVintage; }
    public LocalDate getProductFirstSaleDate() { return productFirstSaleDate; }
    public void setProductFirstSaleDate(LocalDate productFirstSaleDate) { this.productFirstSaleDate = productFirstSaleDate; }
    public Integer getUnitsSold() { return unitsSold; }
    public void setUnitsSold(Integer unitsSold) { this.unitsSold = unitsSold; }
    public String getBasicColor() { return basicColor; }
    public void setBasicColor(String basicColor) { this.basicColor = basicColor; }
    public String getPimProductFlag() { return pimProductFlag; }
    public void setPimProductFlag(String pimProductFlag) { this.pimProductFlag = pimProductFlag; }
    public String getProductColorLongDesc() { return productColorLongDesc; }
    public void setProductColorLongDesc(String productColorLongDesc) { this.productColorLongDesc = productColorLongDesc; }
    public LocalDate getStyleCloseoutDate() { return styleCloseoutDate; }
    public void setStyleCloseoutDate(LocalDate styleCloseoutDate) { this.styleCloseoutDate = styleCloseoutDate; }
    public String getStyleMmstat() { return styleMmstat; }
    public void setStyleMmstat(String styleMmstat) { this.styleMmstat = styleMmstat; }
    public LocalDate getSkuCloseoutDate() { return skuCloseoutDate; }
    public void setSkuCloseoutDate(LocalDate skuCloseoutDate) { this.skuCloseoutDate = skuCloseoutDate; }
}
