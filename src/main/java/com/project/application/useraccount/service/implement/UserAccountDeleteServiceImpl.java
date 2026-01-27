package com.project.application.useraccount.service.implement;

import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.UserAccountDeleteService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.useraccount.service.util.UserAccountValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.UserAccount;
import org.springframework.stereotype.Service;

@Service
public class UserAccountDeleteServiceImpl implements UserAccountDeleteService {
    private final UserAccountFinderService userAccountFinderService;
    private final UserAccountManager userAccountManager;
    private final UserAccountValidatorService userAccountValidatorService;


    public UserAccountDeleteServiceImpl(UserAccountFinderService userAccountFinderService,
                                        UserAccountManager userAccountManager,
                                        UserAccountValidatorService userAccountValidatorService

                        ) {
        this.userAccountFinderService = userAccountFinderService;
        this.userAccountManager = userAccountManager;
        this.userAccountValidatorService = userAccountValidatorService;


    }



    @Override
    @Audit(action = "DELETE_USER_ACCOUNT", targetTable = AuditLogTargetTables.UserAccount)
    public UserAccountInternalReadOnlyDTO deleteUserAccount(@TargetAuditId final Long userAccountId) {
        UserAccount userAccount = userAccountFinderService.quickGetUserAccount(userAccountId);

        userAccountValidatorService.protectDefaultAdmin(userAccount);

        if (userAccount.getIsActive()) {
            throw new Forbidden("Failed to delete user account" +
                    " : User account must have inactive status in order to be deleted.");
        }

        UserAccountInternalReadOnlyDTO dto = userAccountManager.getDTO(userAccount,
                UserAccountInternalReadOnlyDTO.class);

        userAccountManager.deleteAndLog(userAccount,
                "Deleted user account id of " + userAccountId + ".",
                dto);
        return dto;
    }



}
