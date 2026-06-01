package com.momentec.m3pim.controller;

import com.momentec.m3pim.model.*;
import com.momentec.m3pim.service.M3ProductPricingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/m3/product-pricing")
public class M3ProductPricingController {

    private final M3ProductPricingService service;

    public M3ProductPricingController(M3ProductPricingService service) {
        this.service = service;
    }

    @PostMapping("/batches")
    public ResponseEntity<CreateBatchResponse> createBatch(@RequestBody @Valid CreateBatchRequest request) {
        return ResponseEntity.accepted().body(service.createBatch(request));
    }

    @PostMapping("/batches/{batchId}/chunks")
    public ResponseEntity<ChunkAcceptedResponse> sendChunk(
            @PathVariable("batchId") String batchId,
            @RequestBody @Valid ProductPricingChunkRequest request
    ) {
        return ResponseEntity.accepted().body(service.acceptChunk(batchId, request));
    }

    @PostMapping("/batches/{batchId}/submit")
    public ResponseEntity<SubmitBatchResponse> submitBatch(
            @PathVariable("batchId") String batchId
    ) {
        return ResponseEntity.accepted().body(service.submitBatch(batchId));
    }

    @GetMapping("/batches/{batchId}/status")
    public ResponseEntity<BatchStatusResponse> getStatus(
            @PathVariable("batchId") String batchId
    ) {
        return ResponseEntity.ok(service.getStatus(batchId));
    }

    @GetMapping("/batches/{batchId}/errors")
    public ResponseEntity<List<ErrorResponse>> getErrors(
            @PathVariable("batchId") String batchId
    ) {
        return ResponseEntity.ok(service.getErrors(batchId));
    }
}
