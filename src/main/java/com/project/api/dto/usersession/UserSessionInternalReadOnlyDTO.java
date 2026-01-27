package com.project.api.dto.usersession;

import java.time.LocalDateTime;

public class UserSessionInternalReadOnlyDTO {

    private Long userAccountId;
    private Long sessionId;
    private LocalDateTime expireAt;


    public UserSessionInternalReadOnlyDTO() {}


    public void setExpireAt(LocalDateTime expireAt) {
        this.expireAt = expireAt;
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public LocalDateTime getExpireAt() {
        return expireAt;
    }

    public Long getSessionId() {
        return sessionId;
    }
}
