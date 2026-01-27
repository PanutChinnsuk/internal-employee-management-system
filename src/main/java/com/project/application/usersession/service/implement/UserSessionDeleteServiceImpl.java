package com.project.application.usersession.service.implement;

import com.project.application.refreshtoken.RefreshTokenService;
import com.project.application.usersession.service.UserSessionDeleteService;
import com.project.application.usersession.service.UserSessionSecurityService;
import com.project.application.usersession.service.util.UserSessionFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.UserSession;
import org.springframework.stereotype.Service;

@Service
public class UserSessionDeleteServiceImpl implements UserSessionDeleteService {
    private final UserSessionSecurityService userSessionSecurityService;
    private final UserSessionFinderService userSessionFinderService;
    private final GlobalLogger globalLogger;
    private final RefreshTokenService refreshTokenService;


    public UserSessionDeleteServiceImpl(UserSessionSecurityService userSessionSecurityService,
                                        UserSessionFinderService userSessionFinderService,
                                        GlobalLogger globalLogger,
                                        RefreshTokenService refreshTokenService) {
        this.userSessionSecurityService = userSessionSecurityService;
        this.userSessionFinderService = userSessionFinderService;
        this.globalLogger = globalLogger;
        this.refreshTokenService = refreshTokenService;
    }


    @Override
    @Audit(action = "DELETE_USER_SESSION", targetTable = AuditLogTargetTables.UserSession)
    public String deleteUserSession(@TargetAuditId final Long sessionId) {
        UserSession userSession = userSessionFinderService.quickGetUserSession(sessionId);
        if (userSession == null) {return "Session not found by id of " + sessionId + " to delete.";}

        userSessionSecurityService.revokeAllSessions(sessionId);
        refreshTokenService.revokeRefeshTokenBySessionId(sessionId);

        return "Deleted session of id: " + sessionId;
    }
}
