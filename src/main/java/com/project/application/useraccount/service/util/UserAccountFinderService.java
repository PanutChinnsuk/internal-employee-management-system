package com.project.application.useraccount.service.util;


import com.project.core.exception.NotFound;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

@Service
public class UserAccountFinderService {
    private final UserAccountRepository userAccountRepository;
    private final UserAccountValidatorService userAccountValidatorService;

    public UserAccountFinderService(UserAccountRepository userAccountRepository,
                                    UserAccountValidatorService userAccountValidatorService) {
        this.userAccountRepository = userAccountRepository;
        this.userAccountValidatorService = userAccountValidatorService;

    }

   

    public UserAccount quickGetUserAccount(final Long userAccountId) {
        return userAccountRepository
                .findById(userAccountId)
                .orElseThrow(() -> new NotFound("Failed to get user account" +
                        " : User account not found by id of " + userAccountId + "."));
    }

    public UserAccount quickGetUserAccount(final String userName) {
        return userAccountRepository
                .findByUserName(userName)
                .orElseThrow(() -> new NotFound("Failed to get user account" +
                        " : User account not found by username of " + userName + "."));
    }

    public UserAccount getActiveUserAccount(final Long userAccountId) {
        UserAccount userAccount = quickGetUserAccount(userAccountId);
        userAccountValidatorService.validateUserAccountActiveStatus(userAccount);

        return userAccount;
    }

    public UserAccount getActiveUserAccount(final String userName) {
        UserAccount userAccount = quickGetUserAccount(userName);
        userAccountValidatorService.validateUserAccountActiveStatus(userAccount);

        return userAccount;
    }


}
