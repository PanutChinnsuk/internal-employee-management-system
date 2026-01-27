package com.project.application.department.service.implement;

import com.project.application.department.DepartmentManager;
import com.project.application.department.service.DepartmentStatusService;
import com.project.application.department.service.util.DepartmentFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.core.enumlist.DepartmentStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Department;
import org.springframework.stereotype.Service;

@Service
public class DepartmentStatusServiceImpl implements DepartmentStatusService {
    private final GlobalLogger globalLogger;
    private final DepartmentFinderService departmentFinderService;
    private final DepartmentManager departmentManager;

    public DepartmentStatusServiceImpl(GlobalLogger globalLogger,
                                       DepartmentFinderService departmentFinderService,
                                       DepartmentManager departmentManager) {
        this.globalLogger = globalLogger;
        this.departmentFinderService = departmentFinderService;
        this.departmentManager = departmentManager;

    }

    @Override
    @Audit(action = "ARCHIVE_DEPARTMENT", targetTable = AuditLogTargetTables.Department)
    public DepartmentReadOnlyDTO archiveDepartment(@TargetAuditId final Long departmentId) {
        Department department = departmentFinderService.quickGetDepartment(departmentId);

        DepartmentStatus archivedStatus = DepartmentStatus.ARCHIVED;

        String errMsg = "Failed to archive department";

        if (department.getDepartmentStatus() == archivedStatus) {
            globalLogger.globalLog(errMsg +
                    " : Department already have archived status.", null, false);

            throw new Forbidden(errMsg +
                    " : " + "This department id of " + departmentId +
                    " already have archived status.");
        }


        return departmentManager.executeDepartmentUpdate(department,
                "Archived department id of " + departmentId + ".",
                d -> d.changeDepartmentStatus(archivedStatus));

    }

    @Override
    @Audit(action = "UNARCHIVE_DEPARTMENT", targetTable = AuditLogTargetTables.Department)
    public DepartmentReadOnlyDTO unArchiveDepartment(@TargetAuditId final Long departmentId) {
        Department department = departmentFinderService.quickGetDepartment(departmentId);

        String errMsg = "Failed to unarchive department";

        if (department.getDepartmentStatus() != DepartmentStatus.ARCHIVED) {
            globalLogger.globalLog(errMsg +
                    " : Department don't have archived status.", null, false);

            throw new Forbidden(errMsg +
                    " : " + "This department id of " + departmentId +
                    " don't have archived status.");
        }

        return departmentManager.executeDepartmentUpdate(department,
                "Unarchived department id of " +
                        departmentId + ".",
                d -> d.changeDepartmentStatus(DepartmentStatus.ACTIVE));

    }





}
