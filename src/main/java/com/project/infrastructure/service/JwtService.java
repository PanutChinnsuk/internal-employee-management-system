package com.project.infrastructure.service;

import com.project.application.usersession.service.caching.CachedUserSessionClient;
import com.project.infrastructure.config.TokenConfig;
import com.project.infrastructure.model.PinSession;
import com.project.infrastructure.config.TwoFactorConfig;
import com.project.core.exception.TokenError;
import com.project.infrastructure.model.TwoFactorCode;
import com.project.infrastructure.model.UserAccount;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
    private final SecretKeyService secretKeyService;
    private final TwoFactorConfig twoFactorConfig;
    private final TokenConfig tokenConfig;



    public JwtService(SecretKeyService secretKeyService,
                      TwoFactorConfig twoFactorConfig,
                      TokenConfig tokenConfig) {
        this.secretKeyService = secretKeyService;
        this.twoFactorConfig = twoFactorConfig;
        this.tokenConfig = tokenConfig;


    }

    private final String errorMessage = "Failed to generate token.";

    private JwtBuilder baseBuiler(Date expiry) {
        return Jwts.builder()
                .setIssuedAt(new Date())
                .setExpiration(expiry);
    }




    public String generateTokenForUser(final UserAccount userAccount,
                                       final CachedUserSessionClient cachedUserSessionClient) {
        Date thisExpiry = Date.from(Instant.now().plus(tokenConfig.getAccessTokenLifeTime(), ChronoUnit.MINUTES));
        try {
            return baseBuiler(thisExpiry)
                    .setSubject(userAccount.getUserId().toString())
                    .setId(UUID.randomUUID().toString())
                    .claim("accessLevel", userAccount.getAccessLevel().toString())
                    .claim("accountStatus", userAccount.getIsActive().toString())
                    .claim("employeeStatus", userAccount.getEmployee().getEmploymentStatus().toString())

                   //User session
                    .claim("userSessionIdIdentifier", cachedUserSessionClient.getSessionId().toString())
                    //
                    .claim("userSessionTokenIdentifier", cachedUserSessionClient.getSessionToken().toString())

                    .signWith(this.secretKeyService.getKey())
                    .compact();
        }catch (JwtException jwtException) {
            throw new TokenError(errorMessage);
        }


    }



    public String generate2FAToken(final TwoFactorCode twoFactorCode) {

        Date thisExpiry = Date.from(Instant.now().plus(twoFactorConfig.getExpireMinutes(), ChronoUnit.MINUTES));

        try {
            return baseBuiler(thisExpiry)
                    .setSubject(String.valueOf(twoFactorCode.getSessionId()))
                    .signWith(secretKeyService.getKey())
                    .compact();
        }catch (JwtException jwtException) {
            throw new TokenError(errorMessage);
        }
    }

    public String generatePinToken(final PinSession pinSession) {

        Date thisExpiry = Date.from(Instant.now().plus(tokenConfig.getPinTokenLifeTime(), ChronoUnit.SECONDS));

        try {
            return baseBuiler(thisExpiry)
                    .setSubject(String.valueOf(pinSession.getPinId()))
                    .signWith(secretKeyService.getKey())
                    .compact();
        }catch (JwtException jwtException) {
            throw new TokenError(errorMessage);
        }
    }



}
