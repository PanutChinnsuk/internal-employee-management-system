package com.project.application.attendance.service.util;

import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceAuditService {

    public AttendanceAuditService() {

    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Audit(action = "CREATE_ATTENDANCE", targetTable = AuditLogTargetTables.Attendance)
    public void logCreate(@TargetAuditId final Long id) {
        return;
    }
}
