package com.momentec.m3pim.model;

public record CreateBatchResponse(
        String batchId,
        String status,
        Integer recommendedChunkSize,
        String chunkUrl,
        String submitUrl
) {
}
