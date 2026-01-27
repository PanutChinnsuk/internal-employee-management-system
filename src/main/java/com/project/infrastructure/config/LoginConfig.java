package com.project.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security.login")
public class LoginConfig {

    private int maxAttempts;
    private int attemptsInactiveMinutes;
    private int lockMinutes;

    public void setAttemptsInactiveMinutes(int attemptsInactiveMinutes) {
        this.attemptsInactiveMinutes = attemptsInactiveMinutes;
    }

    public void setLockMinutes(int lockMinutes) {
        this.lockMinutes = lockMinutes;
    }

    public void setMaxAttempts(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }

    public int getAttemptsInactiveMinutes() {
        return attemptsInactiveMinutes;
    }

    public int getLockMinutes() {
        return lockMinutes;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }
}
