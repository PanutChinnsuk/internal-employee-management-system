package com.project.api.request.useraccount;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class ForcedUpdateUserAccountPasswordRequest {
    @NotNull
    @PositiveOrZero
    private long userAccountId;

    @NotBlank
    private String forcedPassword;

    public ForcedUpdateUserAccountPasswordRequest() {
        super();
    }

    public void setUserAccountId(long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setForcedPassword(String forcedPassword) {
        this.forcedPassword = forcedPassword;
    }

    public long getUserAccountId() {
        return userAccountId;
    }

    public String getForcedPassword() {
        return forcedPassword;
    }
}
