package com.project.api.request.employee;

import com.project.api.dto.employee.EmployeeCommonInfoUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UpdateEmployeeInfoRequest {


    @Valid
    @NotNull
    private EmployeeCommonInfoUpdateDTO employeeCommonInfoUpdateDTO;

    public UpdateEmployeeInfoRequest() {
        super();
    }



    public void setEmployeeCommonInfoUpdateDTO(EmployeeCommonInfoUpdateDTO employeeCommonInfoUpdateDTO) {
        this.employeeCommonInfoUpdateDTO = employeeCommonInfoUpdateDTO;
    }



    public EmployeeCommonInfoUpdateDTO getEmployeeCommonInfoUpdateDTO() {
        return employeeCommonInfoUpdateDTO;
    }
}
