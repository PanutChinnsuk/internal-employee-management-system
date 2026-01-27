package com.project.api.request.department;

import com.project.api.dto.filter.DepartmentFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class DepartmentViewerRequest {

    @Valid
    @NotNull
    private DepartmentFilterDTO departmentFilterDTO;

    public DepartmentViewerRequest() {
        super();
    }

    public void setDepartmentFilterDTO(DepartmentFilterDTO departmentFilterDTO) {
        this.departmentFilterDTO = departmentFilterDTO;
    }

    public DepartmentFilterDTO getDepartmentFilterDTO() {
        return departmentFilterDTO;
    }
}
