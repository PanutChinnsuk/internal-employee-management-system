package com.project.application.twofactorcode.scheduler;


import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.repository.TwoFactorCodeRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class TwoFactorCodeExpiredCleanUp {
    private final TwoFactorCodeRepository twoFactorCodeRepository;
    private final GlobalLogger globalLogger;

    public TwoFactorCodeExpiredCleanUp(TwoFactorCodeRepository twoFactorCodeRepository,
                                       GlobalLogger globalLogger) {
        this.twoFactorCodeRepository = twoFactorCodeRepository;
        this.globalLogger = globalLogger;
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Scheduled(fixedDelay = 15 * 60 * 1000)
    public void clearExpiredTwoFactors() {
        twoFactorCodeRepository.clearExpired(LocalDateTime.now());
        globalLogger.transactionLog(
                "Cleared expired two factors.",
                "Failed to clear expired two factors."
        );
    }
}
