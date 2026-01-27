package com.project.api.request.employee;

import com.project.api.dto.employee.EmployeeCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateEmployeeRequest {
    @Valid
    @NotNull
    private EmployeeCreateDTO employeeCreateDTO;

    public CreateEmployeeRequest() {
        super();
    }

    public void setEmployeeCreateDTO(EmployeeCreateDTO employeeCreateDTO) {
        this.employeeCreateDTO = employeeCreateDTO;
    }

    public EmployeeCreateDTO getEmployeeCreateDTO() {
        return employeeCreateDTO;
    }
}
