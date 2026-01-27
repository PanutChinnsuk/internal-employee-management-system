package com.project.application.useraccount.service;

import com.project.api.dto.filter.UserAccountFilterDTO;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserAccountViewerService {
    Page<UserAccountInternalReadOnlyDTO> userAccountViewer(Pageable pageable,
                                                           UserAccountFilterDTO filter);

    Page<UserAccountInternalReadOnlyDTO> viewAllUserAccount(Pageable pageable);

    UserAccountInternalReadOnlyDTO viewUserAccountByUserAccountId(Long userAccountId);

    UserAccountPrivateReadOnlyDTO viewCurrentLoggedUserAccount(Long currentAccountId);

}
