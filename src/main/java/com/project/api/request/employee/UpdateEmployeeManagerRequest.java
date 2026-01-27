package com.project.api.request.employee;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeManagerRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    @PositiveOrZero
    private Long managerId;

    public UpdateEmployeeManagerRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getManagerId() {
        return managerId;
    }
}
