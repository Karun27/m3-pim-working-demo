package com.momentec.m3pim.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

/**
 * Either array can be empty (null or []), but not both.
 * @AtLeastOneNonEmpty enforces that at least one of `product` or `pricing`
 * contains records — a chunk with nothing in it is rejected with 400.
 */
@AtLeastOneNonEmpty
public record ProductPricingChunkRequest(

        @NotBlank  String sourceSystem,
        @NotBlank  String loadType,
        @NotNull   LocalDate extractDate,
        @NotNull @Min(1) Integer chunkNumber,
        @NotNull @Min(1) Integer totalChunks,

                   List<@Valid ProductItemPayload> product,
                   List<@Valid PricingPayload>     pricing

) {
}
