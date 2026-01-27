package com.project.api.request.department;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class DepartmentIdRequest {
    @NotNull
    @PositiveOrZero
    private Long departmentId;

    public DepartmentIdRequest() {
        super();
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public Long getDepartmentId() {
        return departmentId;
    }
}
