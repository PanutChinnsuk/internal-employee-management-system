package com.project.application.authentication;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

public interface VerifyService {
    Map<String, String> verifyTwoFactor(HttpServletRequest request, String code, String clientIp);

    Map<String, String> verifyPin(HttpServletRequest request, String pinCode, String clientIp);

}
