package com.project.application.department.service;

import com.project.api.dto.department.DepartmentReadOnlyDTO;

public interface DepartmentStatusService {
    DepartmentReadOnlyDTO archiveDepartment(Long departmentId);

    DepartmentReadOnlyDTO unArchiveDepartment(Long departmentId);

}
