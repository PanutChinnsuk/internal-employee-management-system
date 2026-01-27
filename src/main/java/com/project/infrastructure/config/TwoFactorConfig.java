package com.project.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security.2fa")
public class TwoFactorConfig {

    private int expireMinutes;

    public void setExpireMinutes(int expireMinutes) {
        this.expireMinutes = expireMinutes;
    }

    public int getExpireMinutes() {

        return expireMinutes;
    }
}
