package com.project.api.request.employee;

import com.project.api.dto.filter.EmployeeFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class EmployeeViewerRequest {
    @Valid
    @NotNull
    private EmployeeFilterDTO employeeFilterDTO;

    public EmployeeViewerRequest() {
        super();
    }

    public void setEmployeeFilterDTO(EmployeeFilterDTO employeeFilterDTO) {
        this.employeeFilterDTO = employeeFilterDTO;
    }

    public EmployeeFilterDTO getEmployeeFilterDTO() {
        return employeeFilterDTO;
    }
}
