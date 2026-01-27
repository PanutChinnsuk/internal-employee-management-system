package com.project.application.pinsession;

import com.project.infrastructure.service.PasswordEncoderService;
import com.project.infrastructure.config.TokenConfig;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.PinSession;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.PinSessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class PinService {
    private final PinSessionRepository pinSessionRepository;
    private final TokenConfig tokenConfig;
    private final PasswordEncoderService passwordEncoderService;

    public PinService(PinSessionRepository pinSessionRepository,
                      TokenConfig tokenConfig,
                      PasswordEncoderService passwordEncoderService) {
        this.pinSessionRepository = pinSessionRepository;
        this.tokenConfig = tokenConfig;
        this.passwordEncoderService = passwordEncoderService;
    }



    public PinSession getPinSession(final Long pinId) {
        return pinSessionRepository.findByPinId(pinId)
                .orElseThrow(() -> new Forbidden("Invalid session"));
    }

    public void revokePinSession(final Long pinId) {
        pinSessionRepository.deleteById(pinId);
    }

    public PinSession createPinSession(final UserAccount userAccount,
                                       final String ipAddress) {

        PinSession pinSession = new PinSession(
                userAccount,
                passwordEncoderService.hashed(ipAddress),
                LocalDateTime.now().plus(tokenConfig.getPinTokenLifeTime(), ChronoUnit.SECONDS)

        );

        return pinSessionRepository.save(pinSession);
    }
}
