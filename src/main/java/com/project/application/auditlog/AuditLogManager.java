package com.project.application.auditlog;

import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.AuditLog;
import com.project.infrastructure.repository.AuditLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class AuditLogManager {
    private final AuditLogRepository auditLogRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;


    public AuditLogManager(AuditLogRepository auditLogRepository,
                           GlobalLogger globalLogger,
                           EntityMapperService entityMapperService



    ) {

        this.auditLogRepository = auditLogRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;

    }



    public AuditLogInternalReadOnlyDTO saveAndGetDTO(final AuditLog auditLog,
                                                     final String logMessage) {
        AuditLogInternalReadOnlyDTO saved = entityMapperService
                .globalMapper(auditLogRepository.save(auditLog),
                        AuditLogInternalReadOnlyDTO.class);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }

    public AuditLogInternalReadOnlyDTO getDTO(final AuditLog auditLog) {
        return entityMapperService.globalMapper(
                auditLog, AuditLogInternalReadOnlyDTO.class
        );
    }

    public Page<AuditLogInternalReadOnlyDTO> getDTO(final Page<AuditLog> page) {
        return page.map(
                a -> entityMapperService.globalMapper(
                        a, AuditLogInternalReadOnlyDTO.class
                )
        );
    }







}
