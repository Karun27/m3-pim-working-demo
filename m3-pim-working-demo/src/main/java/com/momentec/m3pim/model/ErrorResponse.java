package com.momentec.m3pim.model;

import java.time.Instant;

public record ErrorResponse(
        String recordIdentifier,
        String recordType,
        String errorCode,
        String errorMessage,
        String fieldName,
        Boolean reprocessAllowed,
        Instant createdAt
) {
}
