package com.project.api.request.department;

import com.project.api.dto.department.DepartmentCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateDepartmentRequest {

    @Valid
    @NotNull
    private DepartmentCreateDTO departmentCreateDTO;

    public CreateDepartmentRequest() {
        super();
    }

    public void setDepartmentCreateDTO(DepartmentCreateDTO departmentCreateDTO) {
        this.departmentCreateDTO = departmentCreateDTO;
    }

    public DepartmentCreateDTO getDepartmentCreateDTO() {
        return departmentCreateDTO;
    }
}
