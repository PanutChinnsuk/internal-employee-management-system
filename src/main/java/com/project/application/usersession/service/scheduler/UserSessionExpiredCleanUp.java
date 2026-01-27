package com.project.application.usersession.service.scheduler;


import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.repository.UserSessionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class UserSessionExpiredCleanUp {
    private final UserSessionRepository userSessionRepository;
    private final GlobalLogger globalLogger;

    public UserSessionExpiredCleanUp(UserSessionRepository userSessionRepository,
                                     GlobalLogger globalLogger) {
        this.userSessionRepository = userSessionRepository;
        this.globalLogger = globalLogger;
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Scheduled(fixedRate = 20 * 60 * 60 * 1000)
    public void clearExpiredUserSessions() {
        userSessionRepository.clearExpired(LocalDateTime.now());
        globalLogger.transactionLog("Cleared expired user session.",
                "Failed to clear expired user session.");
    }


}
