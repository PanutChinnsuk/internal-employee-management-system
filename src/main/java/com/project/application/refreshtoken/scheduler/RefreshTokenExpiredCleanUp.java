package com.project.application.refreshtoken.scheduler;


import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.repository.RefreshTokenRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class RefreshTokenExpiredCleanUp {
    private final RefreshTokenRepository refreshTokenRepository;
    private final GlobalLogger globalLogger;

    public RefreshTokenExpiredCleanUp(RefreshTokenRepository refreshTokenRepository,
                                      GlobalLogger globalLogger) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.globalLogger = globalLogger;
    }

    @Scheduled(fixedRate = 24 * 60 * 60 * 1000)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void clearExpiredRefreshTokens() {
        refreshTokenRepository.clearExpired(LocalDateTime.now());
        globalLogger.transactionLog(
                "Cleared expired refresh tokens.",
                "Failed to clear expired refresh tokens."
        );
    }
}
