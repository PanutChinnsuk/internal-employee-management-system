package com.project.application.authentication.implement;

import com.project.application.authentication.RefreshService;
import com.project.application.authentication.util.TokenSessionCreateService;
import com.project.application.refreshtoken.RefreshTokenService;
import com.project.infrastructure.security.jwttoken.JwtHelper;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.application.usersession.service.caching.CachedUserSessionClient;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.RefreshToken;
import com.project.infrastructure.security.jwttoken.TokenUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class RefreshServiceImpl implements RefreshService {
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoderService passwordEncoderService;
    private final UserSessionSecurityService userSessionSecurityService;
    private final TokenSessionCreateService tokenSessionCreateService;
    private final JwtHelper jwtHelper;

    public RefreshServiceImpl(RefreshTokenService refreshTokenService,
                              PasswordEncoderService passwordEncoderService,
                              UserSessionSecurityService userSessionSecurityService,
                              TokenSessionCreateService tokenSessionCreateService,
                              JwtHelper jwtHelper) {
        this.refreshTokenService = refreshTokenService;
        this.passwordEncoderService = passwordEncoderService;
        this.userSessionSecurityService = userSessionSecurityService;
        this.tokenSessionCreateService = tokenSessionCreateService;
        this.jwtHelper = jwtHelper;
    }


    @Override
    public Map<String, String> refresh(final HttpServletRequest request,
                                       final String clientIp) {
        Cookie[] httpCookies = request.getCookies();



        String errorMessage = "Invalid refresh token.";
        String token = TokenUtils.getNonJwtTokenFromHeader(request,"Refresh",
                "Bearer ");
        System.out.println(token);
        if (token != null) {


            String[] parts = token.split("_", 2);
            if (parts.length != 2) {
                throw new Forbidden(errorMessage);
            }

            String getId = parts[0].trim();
            String getToken = parts[1].trim();

            RefreshToken refreshToken = refreshTokenService.getRefreshTokenById(getId);


            boolean isIpNotMatched = !passwordEncoderService.isHashedMatched(clientIp, refreshToken.getIpAddress());
            boolean isTokenNotMatched = !passwordEncoderService.isHashedMatched(getToken, refreshToken.getToken());
            boolean isExpired = LocalDateTime.now().isAfter(refreshToken.getExpireAt());

            if (isIpNotMatched || isTokenNotMatched || isExpired) {
                refreshTokenService.revokeRefreshToken(refreshToken);
                throw new Forbidden(errorMessage);
            }

            CachedUserSessionClient cachedUserSessionClient =
                    userSessionSecurityService.extendSession(refreshToken.getSessionId());

            refreshTokenService.revokeRefreshToken(refreshToken);

            return tokenSessionCreateService.createAccessAndRefreshToken(refreshToken.getUserAccount(),
                    clientIp, cachedUserSessionClient);
        }



        throw new Forbidden(errorMessage);
    }

}
