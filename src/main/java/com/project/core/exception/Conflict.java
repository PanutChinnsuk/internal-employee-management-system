package com.project.core.exception;

import java.util.Map;

public class Conflict extends RuntimeException {
    private Map<String, Object> err;

    public Conflict(String message, Map<String, Object> err) {
        super(message);
        this.err = err;
    }

    public Map<String, Object> getErr() {
        return err;
    }
}
