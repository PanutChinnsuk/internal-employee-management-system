package com.project.api.request.employee;

import com.project.core.enumlist.EmploymentStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeEmploymentStatusRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    private EmploymentStatus employmentStatus;

    public UpdateEmployeeEmploymentStatusRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmploymentStatus(EmploymentStatus employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }
}
