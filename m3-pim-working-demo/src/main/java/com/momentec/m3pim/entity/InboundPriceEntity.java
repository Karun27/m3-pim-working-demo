package com.momentec.m3pim.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "M3_INBOUND_PRICE")
public class InboundPriceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchId;
    private Integer chunkNumber;
    private String recordStatus;
    private String errorMessage;

    private String priceItemNumber;
    private String productStyle;
    private String productColorCode;
    private String skuColor;
    private String productSize;
    private String level;
    private LocalDate beginEffDt;
    private LocalDate endEffDate;
    private String priceList;
    private String priceListName;
    private String priceListDesc;
    private BigDecimal salesPriceUsd;
    private BigDecimal msrpUsd;
    private BigDecimal salesPriceCad;
    private BigDecimal msrpCad;
    private String latestPrice;
    private BigDecimal msrpSkuUsd;
    private BigDecimal msrpSkuCad;

    public Long getId() { return id; }
    public String getBatchId() { return batchId; }
    public void setBatchId(String batchId) { this.batchId = batchId; }
    public Integer getChunkNumber() { return chunkNumber; }
    public void setChunkNumber(Integer chunkNumber) { this.chunkNumber = chunkNumber; }
    public String getRecordStatus() { return recordStatus; }
    public void setRecordStatus(String recordStatus) { this.recordStatus = recordStatus; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public String getPriceItemNumber() { return priceItemNumber; }
    public void setPriceItemNumber(String priceItemNumber) { this.priceItemNumber = priceItemNumber; }
    public String getProductStyle() { return productStyle; }
    public void setProductStyle(String productStyle) { this.productStyle = productStyle; }
    public String getProductColorCode() { return productColorCode; }
    public void setProductColorCode(String productColorCode) { this.productColorCode = productColorCode; }
    public String getSkuColor() { return skuColor; }
    public void setSkuColor(String skuColor) { this.skuColor = skuColor; }
    public String getProductSize() { return productSize; }
    public void setProductSize(String productSize) { this.productSize = productSize; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public LocalDate getBeginEffDt() { return beginEffDt; }
    public void setBeginEffDt(LocalDate beginEffDt) { this.beginEffDt = beginEffDt; }
    public LocalDate getEndEffDate() { return endEffDate; }
    public void setEndEffDate(LocalDate endEffDate) { this.endEffDate = endEffDate; }
    public String getPriceList() { return priceList; }
    public void setPriceList(String priceList) { this.priceList = priceList; }
    public String getPriceListName() { return priceListName; }
    public void setPriceListName(String priceListName) { this.priceListName = priceListName; }
    public String getPriceListDesc() { return priceListDesc; }
    public void setPriceListDesc(String priceListDesc) { this.priceListDesc = priceListDesc; }
    public BigDecimal getSalesPriceUsd() { return salesPriceUsd; }
    public void setSalesPriceUsd(BigDecimal salesPriceUsd) { this.salesPriceUsd = salesPriceUsd; }
    public BigDecimal getMsrpUsd() { return msrpUsd; }
    public void setMsrpUsd(BigDecimal msrpUsd) { this.msrpUsd = msrpUsd; }
    public BigDecimal getSalesPriceCad() { return salesPriceCad; }
    public void setSalesPriceCad(BigDecimal salesPriceCad) { this.salesPriceCad = salesPriceCad; }
    public BigDecimal getMsrpCad() { return msrpCad; }
    public void setMsrpCad(BigDecimal msrpCad) { this.msrpCad = msrpCad; }
    public String getLatestPrice() { return latestPrice; }
    public void setLatestPrice(String latestPrice) { this.latestPrice = latestPrice; }
    public BigDecimal getMsrpSkuUsd() { return msrpSkuUsd; }
    public void setMsrpSkuUsd(BigDecimal msrpSkuUsd) { this.msrpSkuUsd = msrpSkuUsd; }
    public BigDecimal getMsrpSkuCad() { return msrpSkuCad; }
    public void setMsrpSkuCad(BigDecimal msrpSkuCad) { this.msrpSkuCad = msrpSkuCad; }
}
