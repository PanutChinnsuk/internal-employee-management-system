package com.project.application.useraccount.service.util;

import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserAccountAuditService {

    public UserAccountAuditService() {

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "CREATE_USER_ACCOUNT", targetTable = AuditLogTargetTables.UserAccount)
    public void logCreate(@TargetAuditId final Long id) {
        return;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "UPDATE_USER_ACCOUNT_PASSWORD", targetTable = AuditLogTargetTables.UserAccount)
    public void logUpdate(@TargetAuditId final Long id) {
        return;
    }
}
