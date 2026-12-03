package com.example.notificationservice.exception;

/**
 * Thrown when a request conflicts with existing data (e.g. a duplicate). Mapped to HTTP 409.
 */
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
