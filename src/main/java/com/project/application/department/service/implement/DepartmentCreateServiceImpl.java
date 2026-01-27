package com.project.application.department.service.implement;

import com.project.application.department.DepartmentManager;
import com.project.application.department.service.DepartmentCreateService;
import com.project.application.department.service.util.DepartmentAuditService;
import com.project.application.department.service.util.DepartmentValidatorService;
import com.project.api.dto.department.DepartmentCreateDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.infrastructure.model.Department;
import com.project.core.record.DepartmentCommonField;
import org.springframework.stereotype.Service;

@Service
public class DepartmentCreateServiceImpl implements DepartmentCreateService {

    private final DepartmentValidatorService departmentValidatorService;
    private final DepartmentManager departmentManager;
    private final DepartmentAuditService departmentAuditService;

    public DepartmentCreateServiceImpl(DepartmentValidatorService departmentValidatorService,
                                       DepartmentManager departmentManager,
                                       DepartmentAuditService departmentAuditService) {
        this.departmentValidatorService = departmentValidatorService;
        this.departmentManager = departmentManager;
        this.departmentAuditService = departmentAuditService;
    }



    @Override
    public DepartmentReadOnlyDTO createDepartment(final DepartmentCreateDTO departmentCreateDTO) {
        String departmentName = departmentCreateDTO.getDepartmentName();
        String description = departmentCreateDTO.getDescription();

        DepartmentCommonField departmentCommonField = new DepartmentCommonField(
                departmentName,
                description
        );
        departmentValidatorService.findConflicts(departmentCommonField);

        Department department = new Department(
                departmentName,
                description
        );

        DepartmentReadOnlyDTO saved = departmentManager.saveAndGetDTO(department,
                "Created department.");

        departmentAuditService.logCreate(saved.getDepartmentId());
        return saved;

    }




}
