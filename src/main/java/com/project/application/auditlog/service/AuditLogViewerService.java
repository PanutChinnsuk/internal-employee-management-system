package com.project.application.auditlog.service;

import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.dto.filter.AuditLogFilterDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuditLogViewerService {

    Page<AuditLogInternalReadOnlyDTO> viewAllAuditLog(Pageable pageable);

    AuditLogInternalReadOnlyDTO viewAuditLogByLogId(Long logId);

    Page<AuditLogInternalReadOnlyDTO> auditLogViewer(Pageable pageable, AuditLogFilterDTO filter);

}
