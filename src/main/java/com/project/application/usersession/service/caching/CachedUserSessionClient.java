package com.project.application.usersession.service.caching;

public class CachedUserSessionClient {


    private Long sessionId;
    private String sessionToken;



    public CachedUserSessionClient() {}




    public Long getSessionId() {
        return sessionId;
    }

    public String getSessionToken() { return sessionToken; }





    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final CachedUserSessionClient instance;

        public Builder() {
            instance = new CachedUserSessionClient();
        }



        public Builder sessionId(Long sessionId) {
            instance.sessionId = sessionId;
            return this;
        }

        public Builder sessionToken(String sessionToken) {
            instance.sessionToken = sessionToken;
            return this;
        }




        public CachedUserSessionClient build() {
            return instance;
        }
    }
}
