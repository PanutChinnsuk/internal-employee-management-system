package com.project.api.request.useraccount;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class SetUserAccountActiveStatusRequest {
    @NotNull
    @PositiveOrZero
    private Long userAccountId;

    @NotNull
    private Boolean activeStatus;

    public SetUserAccountActiveStatusRequest() {
        super();
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setActiveStatus(Boolean activeStatus) {
        this.activeStatus = activeStatus;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public Boolean getActiveStatus() {
        return activeStatus;
    }

}
