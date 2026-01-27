package com.project.application.authentication;

import com.project.api.request.authorization.LoginRequest;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthenticationService {
    String login(LoginRequest loginRequest, String clientIp);


    void logOut(HttpServletRequest request);
}
