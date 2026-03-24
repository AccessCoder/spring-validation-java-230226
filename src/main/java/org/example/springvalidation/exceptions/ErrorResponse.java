package org.example.springvalidation.exceptions;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record ErrorResponse(Map<String, String> errors, Instant timestamp) {
}
