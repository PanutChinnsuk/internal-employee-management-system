package com.project.application.useraccount.service.implement;

import com.project.application.system.CurrentUserService;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.util.UserAccountAuditService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.useraccount.service.UserAccountUpdateService;
import com.project.application.useraccount.service.util.UserAccountValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.useraccount.UserAccountPasswordUpdateDTO;
import com.project.api.dto.useraccount.UserAccountPinCreateDTO;
import com.project.api.dto.useraccount.UserAccountPinUpdateDTO;
import com.project.core.enumlist.AccessLevel;
import com.project.infrastructure.model.UserAccount;
import com.project.core.record.UserAccountCommonField;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserAccountUpdateServiceImpl implements UserAccountUpdateService {
    private final PasswordEncoderService passwordEncoderService;
    private final UserAccountFinderService userAccountFinderService;
    private final UserAccountValidatorService userAccountValidatorService;
    private final UserAccountManager userAccountManager;
    private final CurrentUserService currentUserService;
    private final UserAccountAuditService userAccountAuditService;


    public UserAccountUpdateServiceImpl(PasswordEncoderService passwordEncoderService,
                                        UserAccountFinderService userAccountFinderService,
                                        UserAccountValidatorService userAccountValidatorService,
                                        UserAccountManager userAccountManager,
                                        CurrentUserService currentUserService,
                                        UserAccountAuditService userAccountAuditService) {

        this.passwordEncoderService = passwordEncoderService;
        this.userAccountFinderService = userAccountFinderService;
        this.userAccountValidatorService = userAccountValidatorService;
        this.userAccountManager = userAccountManager;
        this.currentUserService = currentUserService;
        this.userAccountAuditService = userAccountAuditService;


    }







    @Override
    @Audit(action = "UPDATE_USER_ACCOUNT_USERNAME", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> updateUserAccountUserName(@TargetAuditId final Long userAccountId,
                                                         final String newUserName) {
        UserAccountCommonField userAccountCommonField = new UserAccountCommonField(
                newUserName
        );
        userAccountValidatorService.findConflicts(userAccountCommonField);

        UserAccount userAccount = userAccountFinderService
                .getActiveUserAccount(userAccountId);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                newUserName,
                ua -> ua.changeUsername(newUserName),
                "username");
    }

    @Override
    public Map<String, Object> updateUserAccountPassword(final UserAccountPasswordUpdateDTO userAccountPasswordUpdateDTO) {
        UserAccount userAccount = userAccountFinderService
                .getActiveUserAccount(currentUserService.getCurrentUserAccountId());

        String newPassword = userAccountPasswordUpdateDTO.getNewPassword();
        String oldPassword = userAccountPasswordUpdateDTO.getOldPassword();


        userAccountValidatorService
                .validateUserPasswordForUpdate(newPassword, oldPassword, userAccount);

        userAccountAuditService.logUpdate(userAccount.getUserId());

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "New password",
                ua -> ua.changeHashedPassword(passwordEncoderService
                        .hashed(newPassword)),
                "password");
    }

    @Override
    @Audit(action = "FORCE_UPDATE_USER_ACCOUNT_PASSWORD", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> forcedUpdateUserAccountPassword(@TargetAuditId final Long userAccountId,
                                                               final String forcedPassword) {
        UserAccount userAccount = userAccountFinderService
                .getActiveUserAccount(userAccountId);

        userAccountValidatorService.protectDefaultAdmin(userAccount);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "New forced password",
                ua -> ua.changeHashedPassword(passwordEncoderService
                        .hashed(forcedPassword)),
                "password");
    }


    @Override
    @Audit(action = "UPDATE_USER_ACCOUNT_ACCESS_LEVEL", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> updateUserAccountAccessLevel(@TargetAuditId final Long userAccountId,
                                                            final AccessLevel accessLevel) {
        UserAccount userAccount = userAccountFinderService
                .getActiveUserAccount(userAccountId);

        userAccountValidatorService.protectDefaultAdmin(userAccount);

        userAccountValidatorService.validateAccessLevelEnum(accessLevel, userAccount);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                accessLevel,
                ua -> ua.changeAccessLevel(accessLevel),
                "access level");
    }

    @Override
    @Audit(action = "UPDATE_USER_ACCOUNT_PIN", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> updateUserAccountPin(final UserAccountPinUpdateDTO userAccountPinUpdateDTO) {
        UserAccount userAccount = userAccountFinderService.getActiveUserAccount(
                currentUserService.getCurrentUserAccountId()
        );

        if (userAccount.getHashedPin() == null) {
            throw new IllegalStateException("User account pin cannot be update if pin don't exists.");
        }

        String newPin = userAccountPinUpdateDTO.getNewPin();
        String oldPin = userAccountPinUpdateDTO.getOldPin();

        userAccountValidatorService.validatePinForUpdate(newPin, oldPin, userAccount);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "Updated pin",
                u -> u.changeHashedPin(passwordEncoderService
                        .hashed(newPin)),
                "pin");
    }

    @Override
    @Audit(action = "SET_USER_ACCOUNT_PIN", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> setUserAccountPin(final UserAccountPinCreateDTO userAccountPinCreateDTO) {
        UserAccount userAccount = userAccountFinderService.getActiveUserAccount(
                currentUserService.getCurrentUserAccountId()
        );

        String pin = userAccountPinCreateDTO.getUnhashedPin();
        String confirmedPin = userAccountPinCreateDTO.getConfirmedPin();

        userAccountValidatorService.validatePin(pin,
                confirmedPin, userAccount);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "Set pin",
                u -> u.changeHashedPin(passwordEncoderService
                        .hashed(pin)),
                "pin");
    }

    @Override
    @Audit(action = "FORCE_REMOVE_USER_ACCOUNT_PIN", targetTable = AuditLogTargetTables.UserAccount)
    public Map<String, Object> forcedRemoveUserAccountPin(final Long userAccountId) {
        UserAccount userAccount = userAccountFinderService.getActiveUserAccount(userAccountId);

        if (userAccount.getHashedPin() == null) {
            throw new IllegalStateException("User account have no pin.");
        }

        userAccountValidatorService.protectDefaultAdmin(userAccount);

        return userAccountManager.executeUserAccountUpdate(userAccount,
                "Removed pin",
                u -> u.changeHashedPin(null),
                "pin");

    }




}
