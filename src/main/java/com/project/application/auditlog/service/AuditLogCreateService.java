package com.project.application.auditlog.service;

import com.project.application.auditlog.AuditLogManager;
import com.project.application.auditlog.service.util.AuditLogFinderService;
import com.project.application.system.CurrentUserService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.infrastructure.model.AuditLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class AuditLogCreateService {
    private final UserAccountFinderService userAccountFinderService;
    private final CurrentUserService currentUserService;
    private final AuditLogManager auditLogManager;



    public AuditLogCreateService(UserAccountFinderService userAccountFinderService,
                                 CurrentUserService currentUserService,
                                 AuditLogFinderService auditLogFinderService,
                                 AuditLogManager auditLogManager


    ) {
        this.userAccountFinderService = userAccountFinderService;
        this.currentUserService = currentUserService;
        this.auditLogManager = auditLogManager;


    }





    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AuditLogInternalReadOnlyDTO createAuditLog(final String action,
                                                      final String targetTable,
                                                      final Long targetId) {
        Set<String> systemActions = Set.of("LOGIN", "LOGOUT", "AUTO");
        boolean notRequiredUser = systemActions.stream().anyMatch(a -> action.contains(a));

        Long currentUserId = notRequiredUser
                ? null
                : currentUserService.getCurrentUserAccountId();




        AuditLog auditLog = new AuditLog(
                currentUserId,
                action,
                targetTable,
                targetId
        );




        return auditLogManager.saveAndGetDTO(auditLog,
                "Created audit log.");
    }






}
