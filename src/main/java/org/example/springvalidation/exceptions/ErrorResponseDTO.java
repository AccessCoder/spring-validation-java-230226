package org.example.springvalidation.exceptions;

import java.time.Instant;

public record ErrorResponseDTO(String message, String code, String url, Instant timestamp) {
}
