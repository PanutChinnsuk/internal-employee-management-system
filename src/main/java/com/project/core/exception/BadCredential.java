package com.project.core.exception;

public class BadCredential extends RuntimeException {
    public BadCredential(String message) {
        super(message);
    }
}
