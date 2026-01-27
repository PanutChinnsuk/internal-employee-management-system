package com.project.application.authentication.util;

import com.project.application.refreshtoken.RefreshTokenService;
import com.project.infrastructure.service.SecureRandomService;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.application.usersession.service.caching.CachedUserSessionClient;
import com.project.infrastructure.model.PinSession;
import com.project.infrastructure.model.RefreshToken;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.service.JwtService;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class TokenSessionCreateService {
    private final JwtService jwtService;
    private final SecureRandomService secureRandomService;
    private final RefreshTokenService refreshTokenService;
    private final UserSessionSecurityService userSessionSecurityService;




    public TokenSessionCreateService(JwtService jwtService,
                                     SecureRandomService secureRandomService,
                                     RefreshTokenService refreshTokenService,
                                     UserSessionSecurityService userSessionSecurityService) {

        this.jwtService = jwtService;
        this.secureRandomService = secureRandomService;
        this.refreshTokenService = refreshTokenService;
        this.userSessionSecurityService = userSessionSecurityService;


    }






    public Map<String, String> createAccessAndRefreshToken(final UserAccount userAccount,
                                                            final String clientIp,
                                                            final CachedUserSessionClient cachedUserSessionClient) {

        String refreshToken = secureRandomService.generateSecureToken(32);


        RefreshToken thisRefreshToken = refreshTokenService.createRefreshToken(
                userAccount,
                refreshToken,
                cachedUserSessionClient.getSessionId(),
                clientIp
        );



        Map<String, String> authMessage = Map.of(
                "AccessToken", jwtService.generateTokenForUser(userAccount, cachedUserSessionClient),
                "RefreshToken", thisRefreshToken.getId().toString() + "_" + refreshToken
        );



        return authMessage;
    }

    public Map<String, String> createPinToken(final PinSession pinSession) {
        return Map.of("PinToken", jwtService.generatePinToken(pinSession));
    }

    public CachedUserSessionClient createClientUserSession(final UserAccount userAccount,
                                                            final String clientIp) {
        return userSessionSecurityService.createUserSession(userAccount, clientIp);
    }
}
