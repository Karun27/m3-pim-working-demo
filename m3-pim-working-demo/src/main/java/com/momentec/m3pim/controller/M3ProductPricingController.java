package com.momentec.m3pim.controller;

import com.momentec.m3pim.model.*;
import com.momentec.m3pim.service.M3ProductPricingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/m3/batches")
public class M3ProductPricingController {

    private final M3ProductPricingService service;

    public M3ProductPricingController(M3ProductPricingService service) {
        this.service = service;
    }

    /**
     * Send a chunk of product + pricing records for a given batch.
     *
     * The batch is auto-created on the first chunk received for a given batchId.
     * Processing is auto-triggered when the last chunk arrives (chunkNumber == totalChunks).
     * Sending the same chunkNumber twice returns 409 Conflict.
     */
    @PostMapping("/{batchId}/chunks")
    public ResponseEntity<ChunkAcceptedResponse> sendChunk(
            @PathVariable("batchId") String batchId,
            @RequestBody @Valid ProductPricingChunkRequest request
    ) {
        return ResponseEntity.accepted().body(service.acceptChunk(batchId, request));
    }

    @GetMapping("/{batchId}/status")
    public ResponseEntity<BatchStatusResponse> getStatus(
            @PathVariable("batchId") String batchId
    ) {
        return ResponseEntity.ok(service.getStatus(batchId));
    }

    @GetMapping("/{batchId}/errors")
    public ResponseEntity<List<ErrorResponse>> getErrors(
            @PathVariable("batchId") String batchId
    ) {
        return ResponseEntity.ok(service.getErrors(batchId));
    }
}
