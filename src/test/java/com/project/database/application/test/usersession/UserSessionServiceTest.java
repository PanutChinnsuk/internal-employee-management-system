package com.project.database.application.test.usersession;


import com.project.api.request.usersession.UserSessionIdRequest;
import com.project.application.service.UserSessionService;
import com.project.application.usersession.service.UserSessionDeleteService;
import com.project.database.application.TestHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserSessionServiceTest {
    @Mock UserSessionDeleteService userSessionDeleteService;

    @InjectMocks
    UserSessionService userSessionService;

    @Test
    void delete_user_session_test() {
        UserSessionIdRequest r1 = new UserSessionIdRequest();
        r1.setSessionId(4L);

        when(userSessionDeleteService.deleteUserSession(anyLong()))
                .thenReturn("string");


        TestHelper.assertNotNullList(userSessionService.deleteUserSession(
                List.of(r1)
        ));

        verify(userSessionDeleteService).deleteUserSession(anyLong());
    }
}