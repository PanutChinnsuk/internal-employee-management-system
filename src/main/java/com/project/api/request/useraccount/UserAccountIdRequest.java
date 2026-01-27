package com.project.api.request.useraccount;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UserAccountIdRequest {
    @NotNull
    @PositiveOrZero
    private Long userAccountId;

    public UserAccountIdRequest() {
        super();
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }
}
