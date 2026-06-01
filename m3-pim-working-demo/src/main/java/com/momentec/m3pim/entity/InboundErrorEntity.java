package com.momentec.m3pim.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "M3_INBOUND_ERROR")
public class InboundErrorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchId;
    private Integer chunkNumber;
    private String recordIdentifier;
    private String recordType;
    private String errorCode;

    @Column(length = 1000)
    private String errorMessage;

    private String fieldName;
    private Boolean reprocessAllowed;
    private Instant createdAt;

    public InboundErrorEntity() {
    }

    public InboundErrorEntity(String batchId, Integer chunkNumber, String recordIdentifier, String recordType, String errorCode, String errorMessage, String fieldName) {
        this.batchId = batchId;
        this.chunkNumber = chunkNumber;
        this.recordIdentifier = recordIdentifier;
        this.recordType = recordType;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.fieldName = fieldName;
        this.reprocessAllowed = true;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getBatchId() { return batchId; }
    public Integer getChunkNumber() { return chunkNumber; }
    public String getRecordIdentifier() { return recordIdentifier; }
    public String getRecordType() { return recordType; }
    public String getErrorCode() { return errorCode; }
    public String getErrorMessage() { return errorMessage; }
    public String getFieldName() { return fieldName; }
    public Boolean getReprocessAllowed() { return reprocessAllowed; }
    public Instant getCreatedAt() { return createdAt; }
}
