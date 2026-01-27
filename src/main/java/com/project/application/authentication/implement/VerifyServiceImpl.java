package com.project.application.authentication.implement;

import com.project.core.AppUtils;
import com.project.application.authentication.VerifyService;
import com.project.application.authentication.util.AuthenticationAuditService;
import com.project.application.authentication.util.TokenSessionCreateService;
import com.project.application.pinsession.PinService;
import com.project.application.system.LoginAttemptService;
import com.project.infrastructure.service.PasswordEncoderService;
import com.project.application.twofactorcode.TwoFactorCodeService;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.PinSession;
import com.project.infrastructure.model.TwoFactorCode;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.repository.UserAccountRepository;
import com.project.infrastructure.security.jwttoken.JwtClaimExtractor;
import com.project.infrastructure.security.jwttoken.JwtHelper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class VerifyServiceImpl implements VerifyService {
    private final JwtHelper jwtHelper;
    private final TwoFactorCodeService twoFactorCodeService;
    private final PasswordEncoderService passwordEncoderService;
    private final UserAccountRepository userAccountRepository;
    private final LoginAttemptService loginAttemptService;
    private final TokenSessionCreateService tokenSessionCreateService;
    private final PinService pinService;
    private final AuthenticationAuditService authenticationAuditService;
    private final JwtClaimExtractor jwtClaimExtractor;

    public VerifyServiceImpl(JwtHelper jwtHelper,
                             TwoFactorCodeService twoFactorCodeService,
                             PasswordEncoderService passwordEncoderService,
                             UserAccountRepository userAccountRepository,
                             LoginAttemptService loginAttemptService,
                             TokenSessionCreateService tokenSessionCreateService,
                             PinService pinService,
                             AuthenticationAuditService authenticationAuditService,
                             JwtClaimExtractor jwtClaimExtractor) {
        this.jwtHelper = jwtHelper;
        this.twoFactorCodeService = twoFactorCodeService;
        this.passwordEncoderService = passwordEncoderService;
        this.userAccountRepository = userAccountRepository;
        this.loginAttemptService = loginAttemptService;
        this.tokenSessionCreateService = tokenSessionCreateService;
        this.pinService = pinService;
        this.authenticationAuditService = authenticationAuditService;
        this.jwtClaimExtractor = jwtClaimExtractor;
    }

    @Override
    public Map<String, String> verifyTwoFactor(final HttpServletRequest request,
                                           final String code,
                                           final String clientIp) {
        String errorMessage = "Invalid verify token.";
        String token = jwtHelper.getTokenWithBearer(request, "Verification");
        if (token != null) {
            //You changed from Long.parseLong to safeParseLong
            Long sessionId = AppUtils.safeParseLong(
                    jwtClaimExtractor.getSubjectFromToken(token)
            );

            TwoFactorCode twoFactorCode = twoFactorCodeService.getTwoFactorCodeBySessionId(
                    sessionId
            );

            UserAccount userAccount = twoFactorCode.getUserAccount();

            boolean isIpNotMatched = !passwordEncoderService.isHashedMatched(clientIp, twoFactorCode.getIpAddress());
            boolean isCodeNotMatched = !passwordEncoderService.isHashedMatched(code, twoFactorCode.getHashedCode());
            boolean isExpired = LocalDateTime.now().isAfter(twoFactorCode.getExpireAt());


            if (isIpNotMatched || isCodeNotMatched || isExpired) {
                twoFactorCodeService.revokeTwoFactorCode(twoFactorCode);
                throw new Forbidden(errorMessage);
            }



            userAccount.changeLastLogin(LocalDateTime.now());
            userAccountRepository.save(userAccount);

            loginAttemptService.clear(clientIp);
            twoFactorCodeService.revokeTwoFactorCode(twoFactorCode);

            boolean userHasPin = userAccount.getHashedPin() != null;
            if (userHasPin) {
                return tokenSessionCreateService
                        .createPinToken(pinService.createPinSession(userAccount, clientIp));
            }

            authenticationAuditService.loginAudit(userAccount.getUserId(), userAccount);
            return tokenSessionCreateService.createAccessAndRefreshToken(userAccount, clientIp,
                    tokenSessionCreateService.createClientUserSession(userAccount, clientIp));


        }

        throw new Forbidden(errorMessage);
    }

    @Override
    public Map<String, String> verifyPin(final HttpServletRequest request,
                                         final String pinCode,
                                         final String clientIp) {
        String errorMessage = "Invalid session.";
        String token = jwtHelper.getTokenWithBearer(request, "Pin");
        if (token != null) {
            Long pinId = AppUtils.safeParseLong(jwtClaimExtractor.getSubjectFromToken(token));

            PinSession pinSession = pinService.getPinSession(pinId);
            UserAccount userAccount = pinSession.getUserAccount();

            boolean isIpNotMatched = !passwordEncoderService.isHashedMatched(clientIp, pinSession.getIpAddress());
            boolean isPinNotMatched = !passwordEncoderService.isHashedMatched(pinCode, userAccount.getHashedPin());
            boolean isExpired = LocalDateTime.now().isAfter(pinSession.getExpireAt());

            if (isIpNotMatched || isPinNotMatched || isExpired) {
                pinService.revokePinSession(pinId);
                throw new Forbidden(errorMessage);
            }



            authenticationAuditService.loginAudit(userAccount.getUserId(), userAccount);
            pinService.revokePinSession(pinId);
            return tokenSessionCreateService.createAccessAndRefreshToken(userAccount, clientIp,
                    tokenSessionCreateService.createClientUserSession(userAccount, clientIp));

        }


        throw new Forbidden(errorMessage);
    }


}
