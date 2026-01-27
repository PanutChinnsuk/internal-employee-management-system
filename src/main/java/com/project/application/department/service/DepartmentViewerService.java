package com.project.application.department.service;

import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.dto.filter.DepartmentFilterDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentViewerService {
    Page<DepartmentReadOnlyDTO> viewAllDepartment(Pageable pageable);

    Page<DepartmentReadOnlyDTO> departmentViewer(Pageable pageable, DepartmentFilterDTO filter);

    DepartmentReadOnlyDTO viewDepartmentById(Long departmentId);

    DepartmentReadOnlyDTO viewCurrentLoggedDepartment(Long currentEmployeeId);

}
