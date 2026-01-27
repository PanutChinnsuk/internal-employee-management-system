package com.project.application.refreshtoken;

import com.project.core.AppUtils;
import com.project.infrastructure.config.TokenConfig;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.RefreshToken;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.RefreshTokenRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenConfig tokenConfig;


    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository,
                               PasswordEncoder passwordEncoder,
                               TokenConfig tokenConfig) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenConfig = tokenConfig;

    }



    public RefreshToken getRefreshTokenById(final String idFromToken) {
        return refreshTokenRepository
                .findById(AppUtils.safeParseLong(idFromToken))
                .orElseThrow(
                () -> new Forbidden("Invalid refresh token session.")
        );

    }

    public void revokeRefreshToken(final RefreshToken refreshToken) {
        refreshTokenRepository.delete(refreshToken);
    }

    public void revokeRefeshTokenBySessionId(final Long sessionId) {
        refreshTokenRepository.deleteBySessionId(sessionId);
    }


    public RefreshToken createRefreshToken(final UserAccount userAccount,
                                           final String token,
                                           final Long sessionId,
                                           final String clientIp) {
        LocalDateTime expireTime = LocalDateTime.now().plus(tokenConfig.getRefreshTokenLifeTime(), ChronoUnit.MINUTES);

        RefreshToken refreshToken = new RefreshToken(
                userAccount,
                passwordEncoder.encode(token),
                expireTime,
                sessionId,
                passwordEncoder.encode(clientIp)
        );

        return refreshTokenRepository.save(refreshToken);
    }
}
