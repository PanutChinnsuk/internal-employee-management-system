package com.project.application.department.service.implement;

import com.project.application.department.DepartmentManager;
import com.project.application.department.service.DepartmentDeleteService;
import com.project.application.department.service.util.DepartmentFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.core.enumlist.DepartmentStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentDeleteServiceImpl implements DepartmentDeleteService {
    private final DepartmentFinderService departmentFinderService;
    private final DepartmentManager departmentManager;


    public DepartmentDeleteServiceImpl(DepartmentRepository departmentRepository,
                                       DepartmentFinderService departmentFinderService,
                                       DepartmentManager departmentManager) {
        this.departmentFinderService = departmentFinderService;
        this.departmentManager = departmentManager;

    }




    @Override
    @Audit(action = "DELETE_DEPARTMENT", targetTable = AuditLogTargetTables.Department)
    public DepartmentReadOnlyDTO deleteDepartment(@TargetAuditId final Long departmentId) {
        Department department = departmentFinderService.quickGetDepartment(departmentId);
        if (department.getDepartmentStatus() != DepartmentStatus.ARCHIVED) {
            throw new Forbidden("Department must be archived" +
                    " in order to be deleted.");
        }

        DepartmentReadOnlyDTO dto = departmentManager.getDTO(department);

        departmentManager.deleteAndLog(department,
                "Deleted department id of " + departmentId + ".",
                dto);

        return dto;
    }





}
