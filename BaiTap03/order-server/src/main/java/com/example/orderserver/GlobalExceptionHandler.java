package com.example.orderserver;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ApiResponseError> handle(HttpServletRequest request) {
        ApiResponseError body = new ApiResponseError(
                Instant.now(), 503, "Service Unavailable", request.getRequestURI());
        return ResponseEntity.status(503).body(body);
    }
}
