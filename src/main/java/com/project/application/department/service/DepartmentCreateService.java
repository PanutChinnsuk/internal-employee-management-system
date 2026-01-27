package com.project.application.department.service;

import com.project.api.dto.department.DepartmentCreateDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;

public interface DepartmentCreateService {
    DepartmentReadOnlyDTO createDepartment(DepartmentCreateDTO departmentCreateDTO);

}
