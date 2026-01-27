package com.project.application.system;

import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.UserAccount;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {
    private final UserAccountFinderService userAccountFinderService;

    public CurrentUserService(UserAccountFinderService userAccountFinderService) {
            this.userAccountFinderService = userAccountFinderService;
    }

    private Long getValidCurrentId(Object principal) {
        if (principal != null && principal instanceof UserAccount ua) {
            return ua.getUserId();
        }


        throw new Forbidden("Invalid principal.");
    }



    public Long getCurrentUserAccountId() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new Forbidden("Unauthenticated access.");
        }

        return getValidCurrentId(authentication.getPrincipal());
    }

    public Long getCurrentLoggedEmployeeId() {
        Long currentUserAccountId = getCurrentUserAccountId();
        return userAccountFinderService.
                quickGetUserAccount(currentUserAccountId)
                .getEmployee()
                .getEmployeeId();
    }



}
