package com.momentec.m3pim.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record CreateBatchRequest(
        @NotBlank String sourceSystem,
        @NotBlank String loadType,
        @NotNull LocalDate extractDate,
        Integer expectedProductCount,
        Integer expectedPricingCount
) {
}
