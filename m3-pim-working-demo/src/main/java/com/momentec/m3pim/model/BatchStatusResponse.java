package com.momentec.m3pim.model;

import java.time.Instant;

public record BatchStatusResponse(
        String batchId,
        String status,
        Integer chunksReceived,
        Integer totalChunks,
        Integer receivedCount,
        Integer processedCount,
        Integer failedCount,
        Instant createdAt,
        Instant submittedAt,
        Instant startedAt,
        Instant completedAt
) {
}
