package com.momentec.m3pim.model;

public record SubmitBatchResponse(
        String batchId,
        String status,
        String message
) {
}
