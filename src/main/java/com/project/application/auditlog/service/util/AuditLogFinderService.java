package com.project.application.auditlog.service.util;

import com.project.core.exception.NotFound;
import com.project.infrastructure.model.AuditLog;
import com.project.infrastructure.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditLogFinderService {
    private final AuditLogRepository auditLogRepository;

    public AuditLogFinderService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }


    public AuditLog quickGetAuditLog(final Long logId) {
        return auditLogRepository.findById(logId).
                orElseThrow(() -> new NotFound("Failed to get audit log" +
                        " : Audit log not found by id of " + logId + "."));
    }
}
