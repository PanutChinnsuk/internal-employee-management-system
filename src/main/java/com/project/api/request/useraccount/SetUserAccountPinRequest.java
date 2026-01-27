package com.project.api.request.useraccount;

import com.project.api.dto.useraccount.UserAccountPinCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class SetUserAccountPinRequest {
    @Valid
    @NotNull
    private UserAccountPinCreateDTO userAccountPinCreateDTO;

    public SetUserAccountPinRequest() {
        super();
    }

    public void setUserAccountPinCreateDTO(UserAccountPinCreateDTO userAccountPinCreateDTO) {
        this.userAccountPinCreateDTO = userAccountPinCreateDTO;
    }

    public UserAccountPinCreateDTO getUserAccountPinCreateDTO() {
        return userAccountPinCreateDTO;
    }
}
