package com.momentec.m3pim.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record ProductPricingChunkRequest(
        @NotNull @Min(1) Integer chunkNumber,
        @NotNull @Min(1) Integer totalChunks,
        @NotEmpty List<@Valid ProductItemPayload> items
) {
}
