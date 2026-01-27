package com.project.application.useraccount.service;

import com.project.api.dto.useraccount.UserAccountCreateDTO;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;

public interface UserAccountCreateService {
    UserAccountInternalReadOnlyDTO createUserAccount(UserAccountCreateDTO userAccountCreateDTO);
}
