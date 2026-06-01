package com.momentec.m3pim.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "M3_INBOUND_BATCH")
public class BatchEntity {

    @Id
    private String batchId;

    private String sourceSystem;
    private String loadType;
    private String status;
    private Integer expectedProductCount;
    private Integer expectedPricingCount;
    private Integer totalChunks;
    private Integer chunksReceived;
    private Integer receivedCount;
    private Integer processedCount;
    private Integer failedCount;
    private Instant createdAt;
    private Instant submittedAt;
    private Instant startedAt;
    private Instant completedAt;

    public BatchEntity() {
    }

    public BatchEntity(String batchId, String sourceSystem, String loadType, Integer expectedProductCount, Integer expectedPricingCount) {
        this.batchId = batchId;
        this.sourceSystem = sourceSystem;
        this.loadType = loadType;
        this.expectedProductCount = expectedProductCount;
        this.expectedPricingCount = expectedPricingCount;
        this.status = "CREATED";
        this.totalChunks = 0;
        this.chunksReceived = 0;
        this.receivedCount = 0;
        this.processedCount = 0;
        this.failedCount = 0;
        this.createdAt = Instant.now();
    }

    public String getBatchId() { return batchId; }
    public void setBatchId(String batchId) { this.batchId = batchId; }
    public String getSourceSystem() { return sourceSystem; }
    public void setSourceSystem(String sourceSystem) { this.sourceSystem = sourceSystem; }
    public String getLoadType() { return loadType; }
    public void setLoadType(String loadType) { this.loadType = loadType; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getExpectedProductCount() { return expectedProductCount; }
    public void setExpectedProductCount(Integer expectedProductCount) { this.expectedProductCount = expectedProductCount; }
    public Integer getExpectedPricingCount() { return expectedPricingCount; }
    public void setExpectedPricingCount(Integer expectedPricingCount) { this.expectedPricingCount = expectedPricingCount; }
    public Integer getTotalChunks() { return totalChunks; }
    public void setTotalChunks(Integer totalChunks) { this.totalChunks = totalChunks; }
    public Integer getChunksReceived() { return chunksReceived; }
    public void setChunksReceived(Integer chunksReceived) { this.chunksReceived = chunksReceived; }
    public Integer getReceivedCount() { return receivedCount; }
    public void setReceivedCount(Integer receivedCount) { this.receivedCount = receivedCount; }
    public Integer getProcessedCount() { return processedCount; }
    public void setProcessedCount(Integer processedCount) { this.processedCount = processedCount; }
    public Integer getFailedCount() { return failedCount; }
    public void setFailedCount(Integer failedCount) { this.failedCount = failedCount; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(Instant submittedAt) { this.submittedAt = submittedAt; }
    public Instant getStartedAt() { return startedAt; }
    public void setStartedAt(Instant startedAt) { this.startedAt = startedAt; }
    public Instant getCompletedAt() { return completedAt; }
    public void setCompletedAt(Instant completedAt) { this.completedAt = completedAt; }
}
