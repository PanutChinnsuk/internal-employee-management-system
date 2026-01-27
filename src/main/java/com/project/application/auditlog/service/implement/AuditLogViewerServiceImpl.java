package com.project.application.auditlog.service.implement;

import com.project.application.auditlog.AuditLogManager;
import com.project.application.auditlog.service.AuditLogViewerService;
import com.project.application.auditlog.service.util.AuditLogFinderService;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.dto.filter.AuditLogFilterDTO;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.AuditLog;
import com.project.infrastructure.repository.AuditLogRepository;
import com.project.infrastructure.specification.AuditLogSpecification;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditLogViewerServiceImpl implements AuditLogViewerService {
    private final GlobalLogger globalLogger;
    private final AuditLogRepository auditLogRepository;
    private final AuditLogSpecification auditLogSpecification;
    private final AuditLogFinderService auditLogFinderService;
    private final AuditLogManager auditLogManager;



    public AuditLogViewerServiceImpl(GlobalLogger globalLogger,
                                     AuditLogRepository auditLogRepository,
                                     AuditLogSpecification auditLogSpecification,
                                     AuditLogFinderService auditLogFinderService,
                                     AuditLogManager auditLogManager


    ) {
        this.globalLogger = globalLogger;
        this.auditLogRepository = auditLogRepository;
        this.auditLogSpecification = auditLogSpecification;
        this.auditLogFinderService = auditLogFinderService;
        this.auditLogManager = auditLogManager;


    }





    private Page<AuditLogInternalReadOnlyDTO> specificationViewer(final Pageable pageable,
                                                                  final Specification<AuditLog> specification) {

        Page<AuditLog> result = specification == null
                ? auditLogRepository.findAll(pageable)
                : auditLogRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<AuditLogInternalReadOnlyDTO> found = auditLogManager.getDTO(result);

        globalLogger.globalLogSetPage(found);
        return found;
    }

    @Override
    public Page<AuditLogInternalReadOnlyDTO> viewAllAuditLog(final Pageable pageable) {
        return specificationViewer(pageable, null);
    }

    @Override
    @Cacheable(value = "auditLogs", key = "#logId")
    public AuditLogInternalReadOnlyDTO viewAuditLogByLogId(final Long logId) {
        AuditLog auditLog = auditLogFinderService.quickGetAuditLog(logId);

        AuditLogInternalReadOnlyDTO dto = auditLogManager.getDTO(auditLog);

        globalLogger.globalLog("Get audit log by id: " + logId + ".",
                null, false);
        return dto;

    }

    @Override
    public Page<AuditLogInternalReadOnlyDTO> auditLogViewer(final Pageable pageable,
                                                            final AuditLogFilterDTO filter) {
        Long userAccountId = filter.getUserAccountId();
        String action = filter.getAction();
        String targetTable = filter.getTargetTable();
        Long targetId = filter.getTargetId();
        LocalDateTime timestampMin = filter.getTimestampMin();
        LocalDateTime timestampMax = filter.getTimestampMax();


        if (GenericHelper.isNotNull(timestampMin, timestampMax)) {
            RangeValidation.startDateNotAfterMaxDate(timestampMin, timestampMax);
        }

        Specification<AuditLog> specification =
                auditLogSpecification.findByUserAccountId(userAccountId)
                        .and(auditLogSpecification.findByAction(action))
                        .and(auditLogSpecification.findByTargetTable(targetTable))
                        .and(auditLogSpecification.findByTargetId(targetId))
                        .and(auditLogSpecification.findByTimestampRange(
                                timestampMin,
                                timestampMax
                        ));

        return specificationViewer(pageable, specification);
    }



}
