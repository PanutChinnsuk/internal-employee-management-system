package com.project.api.request.employee;

import com.project.api.dto.employee.EmployeeInternalInfoUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateEmployeeInternalInfoRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @Valid
    @NotNull
    private EmployeeInternalInfoUpdateDTO employeeInternalInfoUpdateDTO;

    public UpdateEmployeeInternalInfoRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeInternalInfoUpdateDTO(EmployeeInternalInfoUpdateDTO employeeInternalInfoUpdateDTO) {
        this.employeeInternalInfoUpdateDTO = employeeInternalInfoUpdateDTO;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public EmployeeInternalInfoUpdateDTO getEmployeeInternalInfoUpdateDTO() {
        return employeeInternalInfoUpdateDTO;
    }
}
