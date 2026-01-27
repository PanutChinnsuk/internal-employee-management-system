package com.project.api.request.useraccount;

import com.project.api.dto.useraccount.UserAccountPasswordUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UpdateUserAccountPasswordRequest {

    @Valid
    @NotNull
    private UserAccountPasswordUpdateDTO userAccountPasswordUpdateDTO;

    public UpdateUserAccountPasswordRequest() {
        super();
    }


    public void setUserAccountPasswordUpdateDTO(UserAccountPasswordUpdateDTO userAccountPasswordUpdateDTO) {
        this.userAccountPasswordUpdateDTO = userAccountPasswordUpdateDTO;
    }



    public UserAccountPasswordUpdateDTO getUserAccountPasswordUpdateDTO() {
        return userAccountPasswordUpdateDTO;
    }
}
