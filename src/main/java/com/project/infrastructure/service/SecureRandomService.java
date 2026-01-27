package com.project.infrastructure.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;

@Service
public class SecureRandomService {
    private final SecureRandom secureRandom;

    public SecureRandomService(SecureRandom secureRandom) {
        this.secureRandom = secureRandom;
    }


    public String generateCode() {
        int code = secureRandom.nextInt(1_000_000);
        String sendCode = String.format("%06d", code);
        return sendCode;
    }


    public String generateSecureToken(int byteLength) {
        byte[] bytes = new byte[byteLength];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
