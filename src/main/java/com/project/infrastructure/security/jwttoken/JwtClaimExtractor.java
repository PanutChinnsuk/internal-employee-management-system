package com.project.infrastructure.security.jwttoken;

import com.project.core.AppUtils;
import com.project.core.enumlist.AccessLevel;
import com.project.core.enumlist.EmploymentStatus;

import io.jsonwebtoken.Claims;

import org.springframework.stereotype.Component;


import java.time.Instant;


@Component
public class JwtClaimExtractor {
    private final JwtHelper jh;

    public JwtClaimExtractor(JwtHelper jwtHelper) {
        this.jh = jwtHelper;
    }

    public String getSubjectFromToken(String token) {
        return jh.getFromClaim(() -> jh.getClaim(token).getSubject());
    }


    public String getStringClaim(String token, String claim) {

        return jh.getFromClaim(() -> jh.getClaim(token).get(claim).toString());
    }

    public String getTokenUUID(String token) {

        return jh.getFromClaim(() -> jh.getClaim(token).getId());
    }

    public Instant getTokenExpireTime(String token) {
        return jh.getFromClaim(() -> jh.getClaim(token).getExpiration().toInstant());
    }




    public AccessTokenExtracts getAccessTokenExtracts(String token) {
        Claims claims = jh.getClaim(token);


        String bitch = jh.getFromClaim(() -> claims.get("accountStatus").toString());
        String access = jh.getFromClaim(() -> claims.get("accessLevel").toString());
        String status = jh.getFromClaim(() -> claims.get("employeeStatus").toString());


        AccessLevel accessLevel = AccessLevel.valueOf(access);
        Boolean isActiveStatus = Boolean.valueOf(String.valueOf(bitch));
        EmploymentStatus employmentStatus = EmploymentStatus.valueOf(status);

        return new AccessTokenExtracts(
                accessLevel,
                isActiveStatus,
                employmentStatus
        );
    }

    public SessionTokenExtracts getSessionTokenExtracts(String token) {
        Claims claims = jh.getClaim(token);

        String sessionUserId = getSubjectFromToken(token);
        String sessionIdIdentifier = String.valueOf(jh.getFromClaim(() -> claims.get("userSessionIdIdentifier")));
        String sessionTokenIdentifier = String.valueOf(jh.getFromClaim(() -> claims.get("userSessionTokenIdentifier")));

        Long finalTokenId = AppUtils.safeParseLong(sessionUserId);
        Long finalSessionId = AppUtils.safeParseLong(sessionIdIdentifier);




        return new SessionTokenExtracts(
                finalTokenId,
                finalSessionId,
                sessionTokenIdentifier,
                claims.getId()
        );
    }

}
