package com.project.api.request.useraccount;

import com.project.core.enumlist.AccessLevel;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateUserAccountAccessLevelRequest {

    @NotNull
    @PositiveOrZero
    private Long userAccountId;

    @NotNull
    private AccessLevel accessLevel;

    public UpdateUserAccountAccessLevelRequest() {
        super();
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }
}
