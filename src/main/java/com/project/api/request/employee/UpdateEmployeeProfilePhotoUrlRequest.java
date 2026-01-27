package com.project.api.request.employee;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeProfilePhotoUrlRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotBlank
    private String newProfileUrl;

    public UpdateEmployeeProfilePhotoUrlRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setNewProfileUrl(String newProfileUrl) {
        this.newProfileUrl = newProfileUrl;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getNewProfileUrl() {
        return newProfileUrl;
    }
}
