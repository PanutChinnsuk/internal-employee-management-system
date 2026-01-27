package com.project.application.department.service.util;


import com.project.core.exception.NotFound;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentFinderService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentValidatorService departmentValidatorService;



    public DepartmentFinderService(DepartmentRepository departmentRepository,
                                   DepartmentValidatorService departmentValidatorService) {
        this.departmentRepository = departmentRepository;
        this.departmentValidatorService = departmentValidatorService;

    }

    public Department quickGetDepartment(final Long departmentId) {
        return departmentRepository.findById(departmentId).orElseThrow(() -> new
                NotFound("Failed to get department" +
                        " : Department not found by id of " + departmentId + "."));
    }

    public Department getActiveDepartment(final Long departmentId) {
        Department department = quickGetDepartment(departmentId);
        departmentValidatorService.validateDepartmentStatus(department);

        return department;

    }
}
