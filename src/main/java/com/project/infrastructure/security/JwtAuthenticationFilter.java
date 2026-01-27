package com.project.infrastructure.security;

import com.project.core.AppUtils;
import com.project.infrastructure.IpUtils;
import com.project.application.system.CurrentUserService;
import com.project.application.system.JwtTokenBlacklistService;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.usersession.service.caching.CachedUserSessionServer;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.security.jwttoken.*;

import com.project.core.enumlist.AccessLevel;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.exception.TokenError;
import com.project.core.genericvalidation.EnumValidation;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtTokenBlacklistService jwtTokenBlacklistService;
    private final FilterHelper filterHelper;
    private final JwtHelper jwtHelper;
    private final UserSessionSecurityService userSessionSecurityService;
    private final PasswordEncoderService passwordEncoderService;
    private final JwtClaimExtractor jwtClaimExtractor;

    private final UserAccountFinderService userAccountFinderService;
    private final CurrentUserService currentUserService;



    public JwtAuthenticationFilter(CustomUserDetailsService customUserDetailsService,
                                   JwtTokenBlacklistService jwtTokenBlacklistService,
                                   FilterHelper filterHelper,
                                   JwtHelper jwtHelper,
                                   UserSessionSecurityService userSessionSecurityService,
                                   PasswordEncoderService passwordEncoderService,
                                   JwtClaimExtractor jwtClaimExtractor,

                                   UserAccountFinderService userAccountFinderService,
                                   CurrentUserService currentUserService) {
        this.customUserDetailsService = customUserDetailsService;
        this.jwtTokenBlacklistService = jwtTokenBlacklistService;
        this.filterHelper = filterHelper;
        this.jwtHelper = jwtHelper;
        this.userSessionSecurityService = userSessionSecurityService;
        this.passwordEncoderService = passwordEncoderService;
        this.jwtClaimExtractor = jwtClaimExtractor;

        this.userAccountFinderService = userAccountFinderService;
        this.currentUserService = currentUserService;

    }

    private final String sharedErrMsg = "Invalid token,";

    private void validateAccessTokenExtracts(final String token) {
        AccessTokenExtracts extract = jwtClaimExtractor.getAccessTokenExtracts(token);

        Boolean isAccountActiveStatus = extract.getActiveStatus();
        AccessLevel accessLevel = extract.getAccessLevel();
        EmploymentStatus employeeStatus = extract.getEmploymentStatus();

        boolean isNull = isAccountActiveStatus == null ||
                accessLevel == null || employeeStatus == null;

        boolean isNotValid = !isAccountActiveStatus ||
                !EnumValidation.isGlobalEnumValid(accessLevel, EnumValidation.allowedAccessLevel) ||
                employeeStatus == EmploymentStatus.TERMINATED;


        if (isNull || isNotValid) {
            throw new TokenError(sharedErrMsg);
        }

    }


    private void enforceAdminAccess(String token) {
        Claims claims = jwtHelper.getClaim(token);

        AccessLevel accessLevel = AccessLevel.valueOf(jwtHelper.getFromClaim(() -> claims.get("accessLevel")).toString());

        if (accessLevel == AccessLevel.ADMIN) {
            Long userId = currentUserService.getCurrentUserAccountId();
            UserAccount userAccount = userAccountFinderService.quickGetUserAccount(userId);

            if (!userAccount.getIsActive()) {
                throw new Forbidden(sharedErrMsg);
            }
        }
    }

    private void validateSessionToken(String token, HttpServletRequest request) {
        SessionTokenExtracts sessionTokenExtracts = jwtClaimExtractor.getSessionTokenExtracts(token);

        Long userid = sessionTokenExtracts.getUserAccountId();
        Long sessionIdIdentifier = sessionTokenExtracts.getSessionIdIdentifier();
        String sessionTokenIdentifier = sessionTokenExtracts.getSessionTokenIdentifier();
        String ipAddress = IpUtils.getIp(request);
        String tokenUUID = sessionTokenExtracts.getTokenUUID();



        CachedUserSessionServer cachedUserSessionServer = userSessionSecurityService
                .getCachedUserSessionServer(sessionIdIdentifier);

        if (cachedUserSessionServer == null ||
                jwtTokenBlacklistService.isTokenBlacklisted(tokenUUID)) {
             throw new TokenError(sharedErrMsg);
        }



        Long serverUserId = cachedUserSessionServer.getUserAccountId();
        Long serverSessionId = cachedUserSessionServer.getSessionId();
        String serverSessionToken = cachedUserSessionServer.getSessionToken();
        String serverIpAddress = cachedUserSessionServer.getIpAddress();
        LocalDateTime serverExpireAt = cachedUserSessionServer.getExpireAt();




        boolean isBelongTo = (serverSessionId.equals(sessionIdIdentifier))
                && serverUserId.equals(userid);

        boolean isTokenMatched = passwordEncoderService.isHashedMatched(sessionTokenIdentifier,
                serverSessionToken);
        boolean isIpAddressMatched = passwordEncoderService.isHashedMatched(ipAddress,
                serverIpAddress);
        boolean isExpired = LocalDateTime.now().isAfter(serverExpireAt);



        if (!isTokenMatched || !isIpAddressMatched || isExpired || !isBelongTo) {
            throw new TokenError(sharedErrMsg);
        }



    }




    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = jwtHelper.getTokenWithBearer(request,
                "Authorization");
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            validateAccessTokenExtracts(token);

            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                Long extractedId = AppUtils.safeParseLong(jwtClaimExtractor.getSubjectFromToken(token));
                UserDetails userDetails = this.customUserDetailsService.loadUserById(extractedId);
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

            validateSessionToken(token, request);

            // required by my professor for somewhat
            enforceAdminAccess(token);


        }catch (ExpiredJwtException jwtException) {
            filterHelper.setRequestError(response, "Expired token.",
                    401);
            return;
        }catch (TokenError | JwtException e) {
            filterHelper.setRequestError(response, sharedErrMsg,
                    401);
            return;
        }catch (Exception e) {
            filterHelper.setRequestError(response, "Bad token.",
                    401);
            return;
        }



        filterChain.doFilter(request, response);
    }
}
