package com.project.api.request.useraccount;

import com.project.api.dto.useraccount.UserAccountCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateUserAccountRequest {
    @Valid
    @NotNull
    private UserAccountCreateDTO userAccountCreateDTO;

    public CreateUserAccountRequest() {
        super();
    }

    public void setUserAccountCreateDTO(UserAccountCreateDTO userAccountCreateDTO) {
        this.userAccountCreateDTO = userAccountCreateDTO;
    }

    public UserAccountCreateDTO getUserAccountCreateDTO() {
        return userAccountCreateDTO;
    }
}
