package com.project.application.usersession.service;

import com.project.api.dto.filter.UserSessionFilterDTO;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserSessionViewerService {

    UserSessionInternalReadOnlyDTO viewBySessionId(Long sessionId);

    Page<UserSessionInternalReadOnlyDTO> viewAllUserSession(Pageable pageable);

    Page<UserSessionInternalReadOnlyDTO> userSessionViewer(
            Pageable pageable,
            UserSessionFilterDTO userSessionFilterDTO
    );
}
