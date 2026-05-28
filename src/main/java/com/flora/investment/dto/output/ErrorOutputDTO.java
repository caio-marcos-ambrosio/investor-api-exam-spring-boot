package com.flora.investment.dto.output;

import java.time.Instant;

public record ErrorOutputDTO(
    int status,
    String error,
    String message,
    String timestamp
) {
    public ErrorOutputDTO(int status, String error, String message) {
        this(status, error, message, Instant.now().toString());
    }
}