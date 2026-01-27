package com.project.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security.operation")
public class TransactionOperationConfig {
    private int rateLimitMax;
    private int bulkOperationCallMax;
    private int rateLimitResetMinutes;


    public void setBulkOperationCallMax(int bulkOperationCallMax) {
        this.bulkOperationCallMax = bulkOperationCallMax;
    }

    public void setRateLimitMax(int rateLimitMax) {
        this.rateLimitMax = rateLimitMax;
    }

    public void setRateLimitResetMinutes(int rateLimitResetMinutes) {
        this.rateLimitResetMinutes = rateLimitResetMinutes;
    }

    public int getBulkOperationCallMax() {
        return bulkOperationCallMax;
    }

    public int getRateLimitMax() {
        return rateLimitMax;
    }

    public int getRateLimitResetMinutes() {
        return rateLimitResetMinutes;
    }
}
