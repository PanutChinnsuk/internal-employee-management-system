package com.project.api.request.useraccount;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateUserAccountUserNameRequest {
    @NotNull
    @PositiveOrZero
    private Long userAccountId;

    @NotBlank
    private String newUserName;

    public UpdateUserAccountUserNameRequest() {
        super();
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setNewUserName(String newUserName) {
        this.newUserName = newUserName;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public String getNewUserName() {
        return newUserName;
    }
}
