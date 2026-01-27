package com.project.application.department.service;

import com.project.api.dto.department.DepartmentReadOnlyDTO;

public interface DepartmentDeleteService {
    DepartmentReadOnlyDTO deleteDepartment(Long departmentId);

}
