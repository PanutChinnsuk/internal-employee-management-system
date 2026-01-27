package com.project.infrastructure.service;

import com.project.core.exception.ApplicationError;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;

@Service
public class SecretKeyService {

    public SecretKeyService() {

    }

    @Value("${app.secret-key}")
    private String secretKey;

    public Key getKey() {
        try {
            if (secretKey == null) {
                throw new ApplicationError("Failed to set secretKey");
            }

            return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        }catch (Exception e) {
            throw new ApplicationError("Failed to get secretKey, something unexpected happened.");
        }




    }
}
