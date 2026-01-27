package com.project.core.exception;

public class BulkOperationExceeded extends RuntimeException {
    public BulkOperationExceeded(String message) {
        super(message);
    }
}
