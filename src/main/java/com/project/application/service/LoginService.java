package com.project.application.service;

import com.project.application.authentication.AuthenticationService;
import com.project.application.authentication.RefreshService;
import com.project.application.authentication.VerifyService;
import com.project.infrastructure.annotation.customannotation.serviceoperation.LoginOperation;
import com.project.api.request.authorization.LoginRequest;
import com.project.api.request.authorization.VerifyLoginRequest;
import com.project.api.request.authorization.VerifyPinRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service
public class LoginService {
    private final AuthenticationService authenticationService;
    private final RefreshService refreshService;
    private final VerifyService verifyService;

    public LoginService(AuthenticationService authenticationService,
                        RefreshService refreshService,
                        VerifyService verifyService) {
        this.authenticationService = authenticationService;
        this.refreshService = refreshService;
        this.verifyService = verifyService;
    }


    @LoginOperation
    public String login(final LoginRequest loginRequest,
                        final String clientIp) {
        return authenticationService.login(loginRequest,
                clientIp);
    }


    @LoginOperation
    public Map<String, String> verifyTwoFactor(final VerifyLoginRequest verifyLoginRequest,
                                           final HttpServletRequest httpServletRequest,
                                           final String clientIp) {
        return verifyService.verifyTwoFactor(httpServletRequest,
                verifyLoginRequest.getCode(), clientIp);
    }

    @LoginOperation
    public Map<String, String> verifyPin(final VerifyPinRequest verifyPinRequest,
                                         final HttpServletRequest httpServletRequest,
                                         final String clientIp) {
        return verifyService.verifyPin(httpServletRequest,
                verifyPinRequest.getPin(),
                clientIp);
    }

    @LoginOperation
    public Map<String, String> refresh(final HttpServletRequest httpServletRequest,
                                       final String clientIp) {
        return refreshService.refresh(httpServletRequest,
                clientIp);
    }

    @LoginOperation
    public void logout(final HttpServletRequest httpServletRequest) {
        authenticationService.logOut(httpServletRequest);
    }
}
