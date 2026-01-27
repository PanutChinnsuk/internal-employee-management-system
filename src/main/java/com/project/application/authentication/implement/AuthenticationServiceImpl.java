package com.project.application.authentication.implement;

import com.project.application.authentication.AuthenticationService;
import com.project.application.authentication.util.AuthenticationAuditService;
import com.project.application.authentication.util.TokenSessionCreateService;
import com.project.application.pinsession.PinService;
import com.project.application.refreshtoken.RefreshTokenService;
import com.project.application.system.JwtTokenBlacklistService;
import com.project.application.system.LoginAttemptService;
import com.project.infrastructure.security.jwttoken.JwtHelper;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.infrastructure.service.SecureRandomService;
import com.project.application.twofactorcode.TwoFactorCodeService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.core.exception.NotFound;
import com.project.application.email.EmailService;
import com.project.application.email.MailObject;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.TwoFactorCode;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.UserAccountRepository;
import com.project.api.request.authorization.LoginRequest;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.security.jwttoken.JwtClaimExtractor;
import com.project.infrastructure.service.JwtService;
import com.project.infrastructure.security.jwttoken.SessionTokenExtracts;
import com.project.infrastructure.security.jwttoken.TokenUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserAccountFinderService userAccountFinderService;
    private final LoginAttemptService loginAttemptService;
    private final JwtService jwtService;
    private final JwtTokenBlacklistService jwtTokenBlacklistService;
    private final AuthenticationAuditService authenticationAuditService;
    private final JwtClaimExtractor jwtClaimExtractor;
    private final TwoFactorCodeService twoFactorCodeService;
    private final EmailService emailService;
    private final SecureRandomService secureRandomService;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoderService passwordEncoderService;
    private final UserSessionSecurityService userSessionSecurityService;
    private final JwtHelper jwtHelper;




    public AuthenticationServiceImpl(UserAccountFinderService userAccountFinderService,
                                     LoginAttemptService loginAttemptService,
                                     JwtService jwtService,
                                     JwtTokenBlacklistService jwtTokenBlacklistService,
                                     AuthenticationAuditService authenticationAuditService,
                                     UserAccountRepository userAccountRepository,
                                     JwtClaimExtractor jwtClaimExtractor,
                                     TwoFactorCodeService twoFactorCodeService,
                                     EmailService emailService,
                                     SecureRandomService secureRandomService,
                                     RefreshTokenService refreshTokenService,
                                     PasswordEncoderService passwordEncoderService,
                                     UserSessionSecurityService userSessionSecurityService,
                                     PinService pinService,
                                     TokenSessionCreateService tokenSessionCreateService,
                                     JwtHelper jwtHelper) {
        this.userAccountFinderService = userAccountFinderService;
        this.loginAttemptService = loginAttemptService;
        this.jwtService = jwtService;
        this.jwtTokenBlacklistService = jwtTokenBlacklistService;
        this.authenticationAuditService = authenticationAuditService;
        this.jwtClaimExtractor = jwtClaimExtractor;
        this.twoFactorCodeService = twoFactorCodeService;
        this.emailService = emailService;
        this.secureRandomService = secureRandomService;
        this.refreshTokenService = refreshTokenService;
        this.passwordEncoderService = passwordEncoderService;
        this.userSessionSecurityService = userSessionSecurityService;
        this.jwtHelper = jwtHelper;


    }




    @Override
    public String login(final LoginRequest loginRequest, final String clientIp) {
        String accountUserName = loginRequest.getAccountUserName();
        String accountUserPassword = loginRequest.getAccountUserPassword();

        if (loginAttemptService.isLockedLogin(clientIp)) {
            throw new Forbidden("Maximum login attempts reached. Come back later.");
        }

        String errorMessage = "Invalid username or password";

        UserAccount userAccount;
        try {
            userAccount = userAccountFinderService
                    .getActiveUserAccount(accountUserName);
        }catch (NotFound e) {
            throw new Forbidden(errorMessage);
        }

        Employee employee = userAccount.getEmployee();

        if (!passwordEncoderService.isHashedMatched(accountUserPassword, userAccount.getHashedPassword())) {
            loginAttemptService.setLoginAttempt(clientIp);
            throw new Forbidden(errorMessage);
        }

        String code = secureRandomService.generateCode();
        TwoFactorCode twoFactorCode = twoFactorCodeService.createCode(
                userAccount,
                code,
                clientIp
        );




        MailObject mailObject = MailObject.builder()
                .subject("2-Step Verification")
                .message("Your 2-Step verification code: " + code)
                .toAddress(employee.getEmail())
                .build();

          System.out.println("QUICK CODE TEST PURPOSE: " + code);
       // emailService.sendEmail(mailObject);

        return jwtService.generate2FAToken(twoFactorCode);
    }





    @Override
    public void logOut(final HttpServletRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Object currentPrincipal = auth == null
                ? null
                : auth.getPrincipal();

        String token = jwtHelper.getTokenWithBearer(request, "Authorization");
        if (token != null) {
            SessionTokenExtracts extracts = jwtClaimExtractor.getSessionTokenExtracts(token);


            Long sessionIdIdentifier = extracts.getSessionIdIdentifier();
            String sessionTokenIdentifier = extracts.getSessionTokenIdentifier();

            if (userSessionSecurityService.isExistsAndValid(sessionIdIdentifier,
                    sessionTokenIdentifier)) {
                userSessionSecurityService.revokeAllSessions(sessionIdIdentifier);
                refreshTokenService.revokeRefeshTokenBySessionId(sessionIdIdentifier);
            }

            if (currentPrincipal != null && currentPrincipal instanceof UserAccount u) {
                authenticationAuditService.logoutAudit(u.getUserId());
            }


            jwtTokenBlacklistService.blacklistToken(token);
        }


        if (SecurityContextHolder.getContext() != null) {
            SecurityContextHolder.clearContext();
        }




    }
}
