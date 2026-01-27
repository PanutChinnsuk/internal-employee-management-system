package com.project.api.request.employee;

import com.project.core.enumlist.Role;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeRoleRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    private Role role;

    public UpdateEmployeeRoleRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Role getRole() {
        return role;
    }
}
