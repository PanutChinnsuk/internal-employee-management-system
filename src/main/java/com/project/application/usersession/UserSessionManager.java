package com.project.application.usersession;


import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.infrastructure.model.UserSession;
import com.project.infrastructure.repository.UserSessionRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class UserSessionManager {
    private final UserSessionRepository userSessionRepository;
    private final EntityMapperService entityMapperService;

    public UserSessionManager(UserSessionRepository userSessionRepository,
                              EntityMapperService entityMapperService) {
        this.userSessionRepository = userSessionRepository;
        this.entityMapperService = entityMapperService;
    }

    public UserSessionInternalReadOnlyDTO getDTO(final UserSession userSession) {
        return entityMapperService.globalMapper(
                userSession, UserSessionInternalReadOnlyDTO.class
        );
    }


    public Page<UserSessionInternalReadOnlyDTO> getDTO(final Page<UserSession> page) {
        return page.map(us -> entityMapperService.globalMapper(
                us, UserSessionInternalReadOnlyDTO.class
        ));
    }
}
