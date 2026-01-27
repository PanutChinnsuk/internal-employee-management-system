package com.project.application.useraccount.service;

import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;

public interface UserAccountStatusService {
    UserAccountInternalReadOnlyDTO setUserAccountActiveStatus(Long userAccountId,
                                                              Boolean activeStatus);
}
