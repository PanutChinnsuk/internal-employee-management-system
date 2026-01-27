package com.project.application.authentication.util;

import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.UserAccount;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthenticationAuditService {
    private final UserAccountManager userAccountManager;
    private final UserAccountFinderService userAccountFinderService;
    private final GlobalLogger globalLogger;

    public AuthenticationAuditService(UserAccountManager userAccountManager,
                                      UserAccountFinderService userAccountFinderService,
                                      GlobalLogger globalLogger) {
        this.userAccountManager = userAccountManager;
        this.userAccountFinderService = userAccountFinderService;
        this.globalLogger = globalLogger;
    }


    @Audit(action = "LOGIN_USER_ACCOUNT", targetTable = AuditLogTargetTables.UserAccount)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void loginAudit(@TargetAuditId final Long id,
                           final UserAccount userAccount) {
        UserAccountPrivateReadOnlyDTO dto = userAccountManager.getDTO(userAccount,
                UserAccountPrivateReadOnlyDTO.class);
        globalLogger.globalLog("User login:", dto, false);
    }

    @Audit(action = "LOGOUT_USER_ACCOUNT", targetTable = AuditLogTargetTables.UserAccount)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logoutAudit(@TargetAuditId final Long id) {
        UserAccountPrivateReadOnlyDTO dto = userAccountManager
                .getDTO(userAccountFinderService.getActiveUserAccount(id),
                        UserAccountPrivateReadOnlyDTO.class);
        globalLogger.globalLog("User logout:", dto, false);
    }

}
