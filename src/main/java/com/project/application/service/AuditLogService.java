package com.project.application.service;

import com.project.application.auditlog.service.AuditLogViewerService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.request.auditlog.AuditLogIdRequest;
import com.project.api.request.auditlog.AuditLogViewerRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class AuditLogService {
    private final AuditLogViewerService auditLogViewerService;

    public AuditLogService(AuditLogViewerService auditLogViewerService) {
        this.auditLogViewerService = auditLogViewerService;
    }


    @Transactional(readOnly = true)
    @Cacheable(value = "auditLogList", key = "#auditLogViewerRequest.auditLogFilterDTO +" +
            "'-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize" +
            "+ '-' + #pageable.sort.toString() : 'UNPAGED')",
    sync = true)
    public Page<AuditLogInternalReadOnlyDTO> auditLogViewer(final Pageable pageable,
                                                            final AuditLogViewerRequest
                                                    auditLogViewerRequest) {
        return auditLogViewerService.auditLogViewer(pageable,
                auditLogViewerRequest.getAuditLogFilterDTO());

    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allAuditLogs", key = "#pageable.isPaged() ? #pageable.pageNumber +" +
            " '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<AuditLogInternalReadOnlyDTO> viewAllAuditLog(final Pageable pageable) {
        return auditLogViewerService.viewAllAuditLog(pageable);
    }

    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<AuditLogInternalReadOnlyDTO> viewAuditLogByLogId(final List<AuditLogIdRequest>
                                                         auditLogIdRequests) {
        Function<AuditLogIdRequest, AuditLogInternalReadOnlyDTO> f = r ->
                auditLogViewerService.viewAuditLogByLogId(
                        r.getLogId()
                );

        return StreamMapper.map(auditLogIdRequests, f);
    }
}
