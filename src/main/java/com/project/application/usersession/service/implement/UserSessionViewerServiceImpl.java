package com.project.application.usersession.service.implement;


import com.project.core.AppUtils;
import com.project.application.usersession.UserSessionManager;
import com.project.application.usersession.service.UserSessionViewerService;
import com.project.application.usersession.service.util.UserSessionFinderService;
import com.project.api.dto.filter.UserSessionFilterDTO;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.core.exception.NotFound;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.UserSession;
import com.project.infrastructure.repository.UserSessionRepository;
import com.project.infrastructure.specification.UserSessionSpecification;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserSessionViewerServiceImpl implements UserSessionViewerService {
    private final UserSessionManager userSessionManager;
    private final UserSessionSpecification userSessionSpecification;
    private final UserSessionRepository userSessionRepository;
    private final UserSessionFinderService userSessionFinderService;
    private final GlobalLogger globalLogger;
    private final AppUtils appUtils;


    public UserSessionViewerServiceImpl(UserSessionManager userSessionManager,
                                        UserSessionSpecification userSessionSpecification,
                                        UserSessionRepository userSessionRepository,
                                        AppUtils appUtils,
                                        UserSessionFinderService userSessionFinderService,
                                        GlobalLogger globalLogger) {
        this.userSessionManager = userSessionManager;
        this.userSessionSpecification = userSessionSpecification;
        this.userSessionRepository = userSessionRepository;
        this.userSessionFinderService = userSessionFinderService;
        this.appUtils = appUtils;
        this.globalLogger = globalLogger;
    }


    private Page<UserSessionInternalReadOnlyDTO> specificationViewer(final Pageable pageable,
                                                                    final Specification<UserSession> specification) {
        Page<UserSession> result = specification == null
                ? userSessionRepository.findAll(pageable)
                : userSessionRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<UserSessionInternalReadOnlyDTO> found = userSessionManager
                .getDTO(result);

        globalLogger.globalLogSetPage(found);
        return found;
    }

    @Override
    @Cacheable(value = "userSessions", key = "#sessionId", sync = true)
    public UserSessionInternalReadOnlyDTO viewBySessionId(final Long sessionId) {
        UserSession userSession = userSessionFinderService.quickGetUserSession(sessionId);

        if (userSession == null) {
            throw new NotFound("Session not found.");
        }

        UserSessionInternalReadOnlyDTO dto = userSessionManager.getDTO(userSession);

        globalLogger.globalLog("Get user session by id: " + sessionId + ".",
                null, false);
        return dto;
    }

    @Override
    public Page<UserSessionInternalReadOnlyDTO> viewAllUserSession(final Pageable pageable) {
        return specificationViewer(pageable, null);
    }

    @Override
    public Page<UserSessionInternalReadOnlyDTO> userSessionViewer(final Pageable pageable,
                                                             final UserSessionFilterDTO userSessionFilterDTO) {
        Long userAccountId = userSessionFilterDTO.getUserAccountId();
        LocalDateTime expireAtMin = userSessionFilterDTO.getExpireAtMin();
        LocalDateTime expireAtMax = userSessionFilterDTO.getExpireAtMax();

        if (GenericHelper.isNotNull(expireAtMin, expireAtMax)) {
            RangeValidation.startDateNotAfterMaxDate(expireAtMin, expireAtMax);
        }

        Specification<UserSession> specification = userSessionSpecification
                .findByUserAccountId(userAccountId)
                .and(userSessionSpecification.findByExpireRange(
                        expireAtMin,
                        expireAtMax
                ));


        return specificationViewer(pageable, specification);
    }


}
