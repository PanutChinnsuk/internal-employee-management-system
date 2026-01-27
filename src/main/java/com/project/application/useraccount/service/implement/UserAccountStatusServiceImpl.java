package com.project.application.useraccount.service.implement;

import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.useraccount.service.UserAccountStatusService;
import com.project.application.useraccount.service.util.UserAccountValidatorService;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.UserAccount;
import org.springframework.stereotype.Service;

@Service
public class UserAccountStatusServiceImpl implements UserAccountStatusService {
    private final UserAccountFinderService userAccountFinderService;
    private final UserAccountManager userAccountManager;
    private final UserAccountValidatorService userAccountValidatorService;
    private final UserSessionSecurityService userSessionSecurityService;


    public UserAccountStatusServiceImpl(UserAccountFinderService userAccountFinderService,
                                        UserAccountManager userAccountManager,
                                        UserAccountValidatorService userAccountValidatorService,
                                        UserSessionSecurityService userSessionSecurityService) {
        this.userAccountFinderService = userAccountFinderService;
        this.userAccountManager = userAccountManager;
        this.userAccountValidatorService = userAccountValidatorService;
        this.userSessionSecurityService = userSessionSecurityService;

    }




    @Override
    @Audit(action = "SET_USER_ACCOUNT_STATUS", targetTable = AuditLogTargetTables.UserAccount)
    public UserAccountInternalReadOnlyDTO setUserAccountActiveStatus(@TargetAuditId final Long userAccountId,
                                                                     final Boolean activeStatus) {
        UserAccount userAccount = userAccountFinderService.quickGetUserAccount(userAccountId);

        userAccountValidatorService.protectDefaultAdmin(userAccount);

        if (userAccount.getIsActive().equals(activeStatus)) {
            throw new Forbidden("Failed to set user account active status" +
                    " : This user account already have this active status.");
        }

        if (activeStatus == false) {
            userSessionSecurityService.deleteAllSessionByUserAccount(userAccount);
        }

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "Set user account status.",
                ua -> ua.changeIsActive(activeStatus));
    }






}
