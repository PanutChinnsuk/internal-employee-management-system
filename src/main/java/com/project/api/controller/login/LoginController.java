package com.project.api.controller.login;


import com.project.infrastructure.IpUtils;
import com.project.infrastructure.config.TokenConfig;
import com.project.infrastructure.config.TwoFactorConfig;
import com.project.api.request.authorization.LoginRequest;
import com.project.api.request.authorization.VerifyLoginRequest;
import com.project.api.request.authorization.VerifyPinRequest;
import com.project.application.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/authorize")
public class LoginController {
    private final LoginService loginService;
    private final TokenConfig tokenConfig;
    private final TwoFactorConfig twoFactorConfig;

    public LoginController(LoginService loginService,
                           TokenConfig tokenConfig,
                           TwoFactorConfig twoFactorConfig) {
        this.loginService = loginService;
        this.tokenConfig = tokenConfig;
        this.twoFactorConfig = twoFactorConfig;
    }



    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequest loginRequest,
                                        HttpServletRequest httpServletRequest,
                                        HttpServletResponse response) {

        return ResponseEntity.ok(loginService.login(loginRequest,
                IpUtils.getIp(httpServletRequest)));
    }


    @PostMapping("/verify")
    public ResponseEntity<Map<String,String>> verifyTwoFactor(@Valid @RequestBody VerifyLoginRequest verifyLoginRequest,
                                           HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(loginService.verifyTwoFactor(verifyLoginRequest,
                httpServletRequest, IpUtils.getIp(httpServletRequest)));
    }

    @PostMapping("/verifyPin")
    public ResponseEntity<Map<String, String>> verifyPin(@Valid @RequestBody VerifyPinRequest verifyPinRequest,
                                                         HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(loginService.verifyPin(verifyPinRequest,
                httpServletRequest, IpUtils.getIp(httpServletRequest)));
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String,String>> refresh (HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(loginService.refresh(httpServletRequest,
                IpUtils.getIp(httpServletRequest)));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest httpServletRequest) {
        loginService.logout(httpServletRequest);
        return ResponseEntity.ok().build();
    }


}
