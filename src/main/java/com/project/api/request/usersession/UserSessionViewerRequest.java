package com.project.api.request.usersession;

import com.project.api.dto.filter.UserSessionFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UserSessionViewerRequest {
    @Valid
    @NotNull
    private UserSessionFilterDTO userSessionFilterDTO;

    public UserSessionViewerRequest() {
        super();
    }

    public void setUserSessionFilterDTO(UserSessionFilterDTO userSessionFilterDTO) {
        this.userSessionFilterDTO = userSessionFilterDTO;
    }

    public UserSessionFilterDTO getUserSessionFilterDTO() {
        return userSessionFilterDTO;
    }
}
