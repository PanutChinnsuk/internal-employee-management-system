package com.project.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "security.token")
public class TokenConfig {
    private int accessTokenLifeTime;
    private int refreshTokenLifeTime;
    private int sessionTokenLifeTime;
    private int pinTokenLifeTime;

    public void setAccessTokenLifeTime(int accessTokenLifeTime) {
        this.accessTokenLifeTime = accessTokenLifeTime;
    }

    public void setRefreshTokenLifeTime(int refreshTokenLifeTime) {
        this.refreshTokenLifeTime = refreshTokenLifeTime;
    }

    public void setSessionTokenLifeTime(int sessionTokenLifeTime) {
        this.sessionTokenLifeTime = sessionTokenLifeTime;
    }

    public void setPinTokenLifeTime(int pinTokenLifeTime) {
        this.pinTokenLifeTime = pinTokenLifeTime;
    }

    public int getAccessTokenLifeTime() {
        return accessTokenLifeTime;
    }

    public int getRefreshTokenLifeTime() {
        return refreshTokenLifeTime;
    }

    public int getSessionTokenLifeTime() {
        return sessionTokenLifeTime;
    }

    public int getPinTokenLifeTime() {
        return pinTokenLifeTime;
    }
}
