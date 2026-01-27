package com.project.application.department.service;

import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.dto.department.DepartmentUpdateDTO;

public interface DepartmentUpdateService {
    DepartmentReadOnlyDTO updateDepartment(Long departmentId, DepartmentUpdateDTO departmentUpdateDTO);

}
