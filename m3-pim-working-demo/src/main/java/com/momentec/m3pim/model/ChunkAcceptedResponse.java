package com.momentec.m3pim.model;

public record ChunkAcceptedResponse(
        String batchId,
        Integer chunkNumber,
        String status,
        Integer receivedProductCount,
        Integer receivedPricingCount
) {
}
