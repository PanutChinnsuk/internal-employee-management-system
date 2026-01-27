package com.project.api.request.department;

import com.project.api.dto.department.DepartmentUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class UpdateDepartmentRequest {
    @NotNull
    @PositiveOrZero
    private Long departmentId;


    @Valid
    @NotNull
    private DepartmentUpdateDTO departmentUpdateDTO;

    public UpdateDepartmentRequest() {
        super();
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentUpdateDTO(DepartmentUpdateDTO departmentUpdateDTO) {
        this.departmentUpdateDTO = departmentUpdateDTO;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public DepartmentUpdateDTO getDepartmentUpdateDTO() {
        return departmentUpdateDTO;
    }
}
