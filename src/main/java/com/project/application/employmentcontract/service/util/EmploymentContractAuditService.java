package com.project.application.employmentcontract.service.util;

import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmploymentContractAuditService {

    public EmploymentContractAuditService() {

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "CREATE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public void logCreate(@TargetAuditId final Long id) {
        return;
    }
}
