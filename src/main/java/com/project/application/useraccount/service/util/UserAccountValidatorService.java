package com.project.application.useraccount.service.util;


import com.project.infrastructure.service.PasswordEncoderService;
import com.project.core.enumlist.AccessLevel;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.exception.Conflict;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.model.UserAccount;
import com.project.core.record.UserAccountCommonField;
import com.project.infrastructure.repository.UserAccountRepository;
import com.project.core.genericvalidation.EnumValidation;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserAccountValidatorService {
    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoderService passwordEncoderService;


    public UserAccountValidatorService(UserAccountRepository userAccountRepository,
                                       PasswordEncoderService passwordEncoderService) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoderService = passwordEncoderService;

    }

    public void validateUserAccountActiveStatus(final UserAccount userAccount) {
        if (!userAccount.getIsActive() || userAccount.getEmployee().getEmploymentStatus()
                == EmploymentStatus.TERMINATED) {
            throw new Forbidden("This user account is inactive or linked employee is terminated," +
                    " further action applied or by this user account is not allowed.");
        }
    }

    public void validateAccessLevelEnum(final AccessLevel accessLevel,
                                        final UserAccount userAccount) {
        if (!EnumValidation
                .isGlobalEnumValid(accessLevel, EnumValidation
                        .allowedAccessLevel)) {
            throw new Invalidation("access level is invalid.");
        }

        if (userAccount != null) {
            if (userAccount.getAccessLevel() == accessLevel) {
                Map<String, Object> errList = new HashMap<>();
                errList.put("User account id " + userAccount.getUserId(),
                        "Already have this access level.");
                throw new Conflict("User account already have this access level.",
                        errList);
            }
        }
    }

    public void validatePinForUpdate(final String newPin,
                                     final String oldPin,
                                     final UserAccount userAccount) {
        boolean isNewPinEqualToOldPin = newPin.equals(oldPin);
        boolean isOldPinMatchedRealCurrentPin = passwordEncoderService.isHashedMatched(
                oldPin, userAccount.getHashedPin()
        );

        if (isNewPinEqualToOldPin) {
            throw new Invalidation("New pin is equal to old pin.");
        }
        if (!isOldPinMatchedRealCurrentPin) {
            throw new Invalidation("oldPin does not matched to current pin.");
        }
    }

    public void validatePin(final String pin,
                            final String confirmedPin,
                            final UserAccount userAccount) {
        if (!pin.equals(confirmedPin)) {
            throw new Invalidation("Pin is not matched to confirmed pin.");
        }

        if (userAccount.getHashedPin() != null) {
            throw new IllegalArgumentException("User account already have pin.");
        }
    }



    public void findConflicts(final UserAccountCommonField userAccountCommonField) {
        String userName = userAccountCommonField.userName();

        List<UserAccount> conflicts = userAccountRepository.findConflicts(userName);

        Map<String, Object> errorList = conflicts.stream().filter(
                ua -> GenericHelper.isStringMatched(userName,
                        ua.getUserName())
        ).collect(Collectors.toMap(
                ua -> "UserAccount id " + ua.getUserId(),
                ua -> "Already have this userName."
        ));



        if (!errorList.isEmpty()) {
            throw new Conflict("userName is already used.", errorList);
        }
    }

    public void protectDefaultAdmin(final UserAccount userAccount) {
        if ("PANUT_ACCOUNT".equals(userAccount.getUserName()) ||
        userAccount.getUserId() == 6L) {
            throw new Forbidden("Default admin cannot be applied by any change.");
        }
    }

    public void validateUserPasswordForUpdate(final String newPassword,
                                               final String oldPassword,
                                               final UserAccount userAccount) {
        boolean isNewPasswordEqualToOldPassword = newPassword.equals(oldPassword);
        boolean isOldPasswordMatchedRealCurrentPassword = passwordEncoderService.isHashedMatched(
                oldPassword, userAccount.getHashedPassword()
        );

        if (isNewPasswordEqualToOldPassword) {
            throw new Invalidation("newPassword is the same as oldPassword.");
        }

        if (!isOldPasswordMatchedRealCurrentPassword) {
            throw new Invalidation("oldPassword does not matched to current password.");
        }


    }


}
