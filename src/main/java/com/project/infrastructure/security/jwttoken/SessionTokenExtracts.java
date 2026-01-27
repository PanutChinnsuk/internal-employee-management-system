package com.project.infrastructure.security.jwttoken;

import java.time.LocalDateTime;

public class SessionTokenExtracts {
    private Long userAccountId;

    private Long sessionIdIdentifier;


    private String sessionTokenIdentifier;

    private String tokenUUID;









    public SessionTokenExtracts(Long userAccountId,
                                Long sessionId,
                                String sessionToken,
                                String tokenUUID) {
        this.userAccountId = userAccountId;
        this.sessionIdIdentifier = sessionId;
        this.sessionTokenIdentifier = sessionToken;
        this.tokenUUID = tokenUUID;


    }



    public String getSessionTokenIdentifier() {
        return sessionTokenIdentifier;
    }

    public Long getSessionIdIdentifier() {
        return sessionIdIdentifier;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public String getTokenUUID() {
        return tokenUUID;
    }
}
