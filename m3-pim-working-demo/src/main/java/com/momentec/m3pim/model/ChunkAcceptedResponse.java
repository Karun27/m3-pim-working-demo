package com.momentec.m3pim.model;

public record ChunkAcceptedResponse(
        String batchId,
        Integer chunkNumber,
        Integer totalChunks,
        String chunkStatus,
        Integer productsReceived,
        Integer pricingReceived,
        String batchStatus,
        String message
) {
}
