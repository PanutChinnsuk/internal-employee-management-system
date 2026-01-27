package com.project.infrastructure.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordEncoderService {
    private final PasswordEncoder passwordEncoder;

    public PasswordEncoderService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }


    public boolean isHashedMatched(final String raw,
                                    final String hashed) {
        return passwordEncoder.matches(raw,
                hashed);
    }

    public String hashed(final String raw) {
        return passwordEncoder.encode(raw);
    }

}
