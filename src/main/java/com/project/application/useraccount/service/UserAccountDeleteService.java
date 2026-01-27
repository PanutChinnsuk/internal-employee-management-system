package com.project.application.useraccount.service;

import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;

public interface UserAccountDeleteService {
    UserAccountInternalReadOnlyDTO deleteUserAccount(Long userAccountId);
}
