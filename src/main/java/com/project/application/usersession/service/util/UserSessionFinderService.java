package com.project.application.usersession.service.util;

import com.project.infrastructure.model.UserSession;
import com.project.infrastructure.repository.UserSessionRepository;
import org.springframework.stereotype.Service;

@Service
public class UserSessionFinderService {
    private final UserSessionRepository userSessionRepository;

    public UserSessionFinderService(UserSessionRepository userSessionRepository) {
        this.userSessionRepository = userSessionRepository;
    }



    public UserSession quickGetUserSession(final Long sessionId) {
        return userSessionRepository.findById(sessionId).orElse(null);
    }
}
