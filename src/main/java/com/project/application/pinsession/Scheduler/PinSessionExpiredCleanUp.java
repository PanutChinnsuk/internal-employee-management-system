package com.project.application.pinsession.Scheduler;

import com.project.infrastructure.repository.PinSessionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
public class PinSessionExpiredCleanUp {
    private final PinSessionRepository pinSessionRepository;

    public PinSessionExpiredCleanUp(PinSessionRepository pinSessionRepository) {
        this.pinSessionRepository = pinSessionRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Scheduled(fixedDelay = 30 * 60 * 1000)
    public void clearExpired() {
        pinSessionRepository.clearExpired(LocalDateTime.now());
    }
}
