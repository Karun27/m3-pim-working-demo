package com.momentec.m3pim.controller;

import com.momentec.m3pim.model.*;
import com.momentec.m3pim.service.M3DirectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/m3")
public class M3DirectController {

    private final M3DirectService directService;

    public M3DirectController(M3DirectService directService) {
        this.directService = directService;
    }

    @PostMapping("/products")
    public ResponseEntity<?> upsertProduct(@RequestBody @Valid ProductItemPayload request) {
        return ResponseEntity.accepted().body(directService.upsertProduct(request));
    }

    @PostMapping("/pricing")
    public ResponseEntity<?> upsertPricing(@RequestBody @Valid PricingPayload request) {
        return ResponseEntity.accepted().body(directService.upsertPricing(request));
    }

    @PostMapping("/products-pricing")
    public ResponseEntity<?> upsertProductWithPricing(@RequestBody @Valid ProductItemPayload request) {
        return ResponseEntity.accepted().body(directService.upsertProductWithPricing(request));
    }

    @GetMapping("/products/{productSku}")
    public ResponseEntity<?> getProduct(@PathVariable("productSku") String productSku) {
        return ResponseEntity.ok(directService.getProduct(productSku));
    }

    @GetMapping("/pricing/{priceItemNumber}")
    public ResponseEntity<?> getPricing(@PathVariable("priceItemNumber") String priceItemNumber) {
        return ResponseEntity.ok(directService.getPricing(priceItemNumber));
    }
}