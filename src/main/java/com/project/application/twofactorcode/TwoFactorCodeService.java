package com.project.application.twofactorcode;


import com.project.infrastructure.service.PasswordEncoderService;
import com.project.infrastructure.config.TwoFactorConfig;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.TwoFactorCode;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.TwoFactorCodeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class TwoFactorCodeService {
    private final TwoFactorCodeRepository twoFactorCodeRepository;
    private final PasswordEncoderService passwordEncoderService;
    private final TwoFactorConfig twoFactorConfig;


    public TwoFactorCodeService(TwoFactorCodeRepository twoFactorCodeRepository,
                                PasswordEncoderService passwordEncoderService,
                                TwoFactorConfig twoFactorConfig) {
        this.twoFactorCodeRepository = twoFactorCodeRepository;
        this.passwordEncoderService = passwordEncoderService;
        this.twoFactorConfig = twoFactorConfig;

    }




    public TwoFactorCode getTwoFactorCodeBySessionId(final Long sessionId) {
        return twoFactorCodeRepository.findBySessionId(sessionId).orElseThrow(
                () -> new Forbidden("Invalid session.")
        );
    }

    public void revokeTwoFactorCode(final TwoFactorCode twoFactorCode) {
        twoFactorCodeRepository.delete(twoFactorCode);
    }


    public TwoFactorCode createCode(final UserAccount userAccount,
                                    final String code,
                                    final String ipAddress) {
        TwoFactorCode twoFactorCode = new TwoFactorCode(
                userAccount,
                passwordEncoderService.hashed(code),
                LocalDateTime.now().plus(twoFactorConfig.getExpireMinutes(), ChronoUnit.MINUTES),
                passwordEncoderService.hashed(ipAddress)

        );

        return twoFactorCodeRepository.save(twoFactorCode);
    }
}
