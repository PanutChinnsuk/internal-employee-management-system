package com.project.application.department.service.implement;

import com.project.application.department.DepartmentManager;
import com.project.application.department.service.DepartmentUpdateService;
import com.project.application.department.service.util.DepartmentFinderService;
import com.project.application.department.service.util.DepartmentValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.department.DepartmentUpdateDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.infrastructure.model.Department;
import com.project.core.record.DepartmentCommonField;
import org.springframework.stereotype.Service;

@Service
public class DepartmentUpdateServiceImpl implements DepartmentUpdateService {
    private final DepartmentFinderService departmentFinderService;
    private final DepartmentValidatorService departmentValidatorService;
    private final DepartmentManager departmentManager;

    public DepartmentUpdateServiceImpl(DepartmentFinderService departmentFinderService,
                                       DepartmentValidatorService departmentValidatorService,
                                       DepartmentManager departmentManager) {
        this.departmentFinderService = departmentFinderService;
        this.departmentValidatorService = departmentValidatorService;
        this.departmentManager = departmentManager;
    }




    @Override
    @Audit(action = "UPDATE_DEPARTMENT", targetTable = AuditLogTargetTables.Department)
    public DepartmentReadOnlyDTO updateDepartment(@TargetAuditId final Long departmentId,
                                                  final DepartmentUpdateDTO departmentUpdateDTO) {
        String departmentName = departmentUpdateDTO.getDepartmentName();
        String description = departmentUpdateDTO.getDescription();

        DepartmentCommonField departmentCommonField = new DepartmentCommonField(
                departmentName,
                description
        );
        departmentValidatorService.findConflicts(departmentCommonField);

        Department department = departmentFinderService.getActiveDepartment(departmentId);

        if (departmentName != null) {department.changeDepartmentName(departmentName);}

        if (description != null) {department.changeDescription(description);}

        return departmentManager.saveAndGetDTO(department,
                "Updated department id of " + departmentId + ".");
    }







}
