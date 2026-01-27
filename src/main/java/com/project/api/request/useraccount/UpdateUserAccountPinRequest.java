package com.project.api.request.useraccount;

import com.project.api.dto.useraccount.UserAccountPinUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UpdateUserAccountPinRequest {
    @Valid
    @NotNull
    private UserAccountPinUpdateDTO userAccountPinUpdateDTO;

    public UpdateUserAccountPinRequest() {
        super();
    }

    public void setUserAccountPinUpdateDTO(UserAccountPinUpdateDTO userAccountPinUpdateDTO) {
        this.userAccountPinUpdateDTO = userAccountPinUpdateDTO;
    }

    public UserAccountPinUpdateDTO getUserAccountPinUpdateDTO() {
        return userAccountPinUpdateDTO;
    }
}
