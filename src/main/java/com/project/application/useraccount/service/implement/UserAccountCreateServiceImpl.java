package com.project.application.useraccount.service.implement;

import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.application.useraccount.UserAccountManager;
import com.project.application.useraccount.service.UserAccountCreateService;
import com.project.application.useraccount.service.util.UserAccountAuditService;
import com.project.application.useraccount.service.util.UserAccountValidatorService;
import com.project.api.dto.useraccount.UserAccountCreateDTO;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.UserAccount;
import com.project.core.record.UserAccountCommonField;
import com.project.infrastructure.repository.UserAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserAccountCreateServiceImpl implements UserAccountCreateService {
    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoderService passwordEncoderService;
    private final UserAccountValidatorService userAccountValidatorService;
    private final EmployeeFinderService employeeFinderService;
    private final EmployeeValidatorService employeeValidatorService;
    private final UserAccountManager userAccountManager;
    private final UserAccountAuditService userAccountAuditService;


    public UserAccountCreateServiceImpl(UserAccountRepository userAccountRepository,
                                        PasswordEncoder passwordEncoder,
                                        UserAccountValidatorService userAccountValidatorService,
                                        EmployeeFinderService employeeFinderService,
                                        EmployeeValidatorService employeeValidatorService,
                                        UserAccountManager userAccountManager,
                                        UserAccountAuditService userAccountAuditService,
                                        PasswordEncoderService passwordEncoderService
                        ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoderService = passwordEncoderService;
        this.userAccountValidatorService = userAccountValidatorService;
        this.employeeFinderService = employeeFinderService;
        this.employeeValidatorService = employeeValidatorService;
        this.userAccountManager = userAccountManager;
        this.userAccountAuditService = userAccountAuditService;

    }




    @Override
    public UserAccountInternalReadOnlyDTO createUserAccount(final UserAccountCreateDTO userAccountCreateDTO) {
        String errMsg = "Failed to create user account";

        Long employeeId = userAccountCreateDTO.getEmployeeId();
        String userName = userAccountCreateDTO.getUserName();
        String unhashedPassword = userAccountCreateDTO.getUnhashedPassword();
        String confirmedPassword = userAccountCreateDTO.getConfirmedPassword();




        UserAccountCommonField userAccountCommonField = new UserAccountCommonField(
                userName
        );

        userAccountValidatorService.findConflicts(userAccountCommonField);
        if (!unhashedPassword.equals(confirmedPassword)) {
            throw new IllegalArgumentException(errMsg +
                    " : Password is not matched to confirmed password.");
        }

        Employee getEmployee = employeeFinderService.quickGetEmployee(employeeId);
        employeeValidatorService.validateEmployeeStatus(getEmployee);

        Optional<UserAccount> isEmployeeAlreadyHasAccount =
                userAccountRepository.findCreatedAccount(getEmployee);

        if (isEmployeeAlreadyHasAccount.isPresent()) {
            throw new Forbidden(errMsg +
                    " : This employee already have an account.");
        }

        UserAccount userAccount = new UserAccount(
                getEmployee,
                userName,
                passwordEncoderService.hashed(unhashedPassword)
        );

        UserAccountInternalReadOnlyDTO saved = userAccountManager.saveAndGetDTO(userAccount,
                "Created user account.");


        userAccountAuditService.logCreate(saved.getUserId());
        return saved;

    }



}
