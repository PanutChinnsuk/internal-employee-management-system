package com.project.infrastructure.security.jwttoken;

import com.project.infrastructure.service.SecretKeyService;
import com.project.core.exception.TokenError;
import io.jsonwebtoken.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.util.function.Supplier;

@Service
public class JwtHelper {
    private final SecretKeyService secretKeyService;

    private final String errMsg = "Bad token.";

    public JwtHelper(SecretKeyService secretKeyService) {
        this.secretKeyService = secretKeyService;
    }

    private Jws<Claims> getValidatedParser(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(this.secretKeyService.getKey())
                .build()
                .parseClaimsJws(token);
    }


    public Claims getClaim(String token) {
        try {
            return getValidatedParser(token)
                    .getBody();
        }catch (JwtException jwtException) {

            throw new TokenError(errMsg);
        }

    }

    public boolean isTokenValid(String token) {
        try {
            // ??
            getValidatedParser(token);
            return true;
        }catch (JwtException jwtException) {
            return false;
        }
    }

    public String getTokenWithBearer(final HttpServletRequest request,
                                     final String headerTarget) {
        String header = request.getHeader(headerTarget);
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (isTokenValid(token)) {return token;}
        }

        return null;
    }

    public <T> T getFromClaim(Supplier<T> supplier) {
        T object = supplier.get();
        if (object == null) {
            throw new TokenError(errMsg);
        }

        return object;
    }








}
