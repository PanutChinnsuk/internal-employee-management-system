package com.project.application.employee.service.util;

import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeAuditService {

    public EmployeeAuditService() {

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "CREATE_EMPLOYEE", targetTable = AuditLogTargetTables.Employee)
    public void logCreate(@TargetAuditId final Long id) {
        return;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "UPDATE_EMPLOYEE_INFO", targetTable = AuditLogTargetTables.Employee)
    public void logUpdate(@TargetAuditId final Long id) {
        return;
    }
}
