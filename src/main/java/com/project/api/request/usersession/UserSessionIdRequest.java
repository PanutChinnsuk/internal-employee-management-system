package com.project.api.request.usersession;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UserSessionIdRequest {
    @NotNull
    @PositiveOrZero
    private Long sessionId;


    public UserSessionIdRequest() {
        super();
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getSessionId() {
        return sessionId;
    }
}
