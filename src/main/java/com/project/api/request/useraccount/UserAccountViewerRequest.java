package com.project.api.request.useraccount;

import com.project.api.dto.filter.UserAccountFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UserAccountViewerRequest {
    @Valid
    @NotNull
    private UserAccountFilterDTO userAccountFilterDTO;

    public UserAccountViewerRequest() {
        super();
    }

    public void setUserAccountFilterDTO(UserAccountFilterDTO userAccountFilterDTO) {
        this.userAccountFilterDTO = userAccountFilterDTO;
    }

    public UserAccountFilterDTO getUserAccountFilterDTO() {
        return userAccountFilterDTO;
    }
}
