package com.project.api.request.employee;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeDepartmentRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    @PositiveOrZero
    private Long departmentId;

    public UpdateEmployeeDepartmentRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getDepartmentId() {
        return departmentId;
    }
}
