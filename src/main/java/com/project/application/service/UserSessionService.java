package com.project.application.service;

import com.project.infrastructure.StreamMapper;
import com.project.application.usersession.service.UserSessionDeleteService;
import com.project.application.usersession.service.UserSessionViewerService;
import com.project.infrastructure.annotation.customannotation.serviceoperation.UserSessionWriteOperation;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.api.request.usersession.UserSessionIdRequest;
import com.project.api.request.usersession.UserSessionViewerRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class UserSessionService {
    private final UserSessionViewerService userSessionViewerService;
    private final UserSessionDeleteService userSessionDeleteService;

    public UserSessionService(UserSessionViewerService userSessionViewerService,
                              UserSessionDeleteService userSessionDeleteService) {
        this.userSessionViewerService = userSessionViewerService;
        this.userSessionDeleteService = userSessionDeleteService;
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "userSessionList", key = "#userSessionViewerRequest.userSessionFilterDTO + '-' + " +
            "(#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED')",
    sync = true)
    public Page<UserSessionInternalReadOnlyDTO> userSessionViewer(final Pageable pageable,
                                                                  final UserSessionViewerRequest userSessionViewerRequest) {
        return userSessionViewerService.userSessionViewer(pageable,
                userSessionViewerRequest.getUserSessionFilterDTO());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allUserSessions", key = "#pageable.isPaged() ?" +
            " #pageable.pageNumber + '-' + #pageable.pageSize +" +
            " '-' + #pageable.sort.toString() : 'UNPAGED'")
    public Page<UserSessionInternalReadOnlyDTO> viewAllUserSession(final Pageable pageable) {
        return userSessionViewerService.viewAllUserSession(pageable);
    }

    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<UserSessionInternalReadOnlyDTO> viewBySessionId(final List<UserSessionIdRequest>
                                                    userSessionIdRequests) {
        Function<UserSessionIdRequest, UserSessionInternalReadOnlyDTO> f = r ->
                userSessionViewerService.viewBySessionId(r.getSessionId());

        return StreamMapper.map(userSessionIdRequests, f);
    }

    @UserSessionWriteOperation
    public List<String> deleteUserSession(final List<UserSessionIdRequest> userSessionIdRequests) {
        Function<UserSessionIdRequest, String> f = r ->
                userSessionDeleteService.deleteUserSession(r.getSessionId());

        return StreamMapper.map(userSessionIdRequests, f);
    }
}
