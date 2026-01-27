package com.project.application.usersession.service.caching;

import java.time.LocalDateTime;

public class CachedUserSessionServer {

    private Long userAccountId;
    private Long sessionId;
    private String sessionToken;
    private String ipAddress;
    private LocalDateTime expireAt;


    public CachedUserSessionServer() {}


    public Long getUserAccountId() { return userAccountId; }

    public Long getSessionId() {
        return sessionId;
    }

    public String getSessionToken() { return sessionToken; }
    public String getIpAddress() { return ipAddress; }
    public LocalDateTime getExpireAt() { return expireAt; }



    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final CachedUserSessionServer instance;

        public Builder() {
            instance = new CachedUserSessionServer();
        }

        public Builder userAccountId(Long userAccountId) {
            instance.userAccountId = userAccountId;
            return this;
        }

        public Builder sessionId(Long sessionId) {
            instance.sessionId = sessionId;
            return this;
        }

        public Builder sessionToken(String sessionToken) {
            instance.sessionToken = sessionToken;
            return this;
        }

        public Builder ipAddress(String ipAddress) {
            instance.ipAddress = ipAddress;
            return this;
        }

        public Builder expireAt(LocalDateTime expireAt) {
            instance.expireAt = expireAt;
            return this;
        }



        public CachedUserSessionServer build() {
            return instance;
        }
    }



}
