package com.project.database.application.test.useraccount;

import com.project.api.dto.useraccount.UserAccountCreateDTO;
import com.project.api.dto.useraccount.UserAccountPasswordUpdateDTO;
import com.project.api.dto.useraccount.UserAccountPinCreateDTO;
import com.project.api.dto.useraccount.UserAccountPinUpdateDTO;
import com.project.api.request.useraccount.*;
import com.project.application.service.UserAccountService;
import com.project.application.useraccount.service.*;
import com.project.core.enumlist.AccessLevel;
import com.project.database.application.TestHelper;
import com.project.database.application.requesttemplate.TestObjectTemplate;
import com.project.database.application.requesttemplate.useraccount.UserAccountObjectTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class UserAccountServiceTest {
    @Mock UserAccountCreateService userAccountCreateService;
    @Mock UserAccountDeleteService userAccountDeleteService;
    @Mock UserAccountStatusService userAccountStatusService;
    @Mock UserAccountUpdateService userAccountUpdateService;
    @Mock UserAccountViewerService userAccountViewerService;

    @InjectMocks
    UserAccountService userAccountService;


    @Test
    void create_user_account_test() {
        UserAccountCreateDTO createDTO = UserAccountObjectTemplate
                .getUserAccountCreateDTO(
                        21L,
                        "nameTestUserName12",
                        "password",
                        "password"
                );

        CreateUserAccountRequest r1 = new CreateUserAccountRequest();
        r1.setUserAccountCreateDTO(createDTO);

        when(userAccountCreateService.createUserAccount(any(UserAccountCreateDTO.class)))
                .thenReturn(UserAccountObjectTemplate.getUserAccountInternalDTO());


        TestHelper.assertNotNullList(userAccountService.createUserAccount(
                List.of(r1)
        ));

        verify(userAccountCreateService)
                .createUserAccount(any(UserAccountCreateDTO.class));


    }

    @Test
    void delete_user_account_test() {
        UserAccountIdRequest r1 = new UserAccountIdRequest();
        r1.setUserAccountId(5L);

        when(userAccountDeleteService.deleteUserAccount(anyLong()))
                .thenReturn(UserAccountObjectTemplate.getUserAccountInternalDTO());

        TestHelper.assertNotNullList(userAccountService.deleteUserAccount(
                List.of(r1)
        ));

        verify(userAccountDeleteService)
                .deleteUserAccount(anyLong());

    }

    @Test
    void set_user_account_status_test() {
        SetUserAccountActiveStatusRequest r1 = new SetUserAccountActiveStatusRequest();
        r1.setUserAccountId(7L);
        r1.setActiveStatus(false);

        when(userAccountStatusService.setUserAccountActiveStatus(
                anyLong(),
                anyBoolean()
        )).thenReturn(UserAccountObjectTemplate.getUserAccountInternalDTO());

        TestHelper.assertNotNullList(userAccountService
                .setUserAccountActiveStatus(List.of(
                        r1
                )));

        verify(userAccountStatusService)
                .setUserAccountActiveStatus(anyLong(), anyBoolean());
    }

    @Test
    void update_user_name_test() {
        UpdateUserAccountUserNameRequest r1 = new UpdateUserAccountUserNameRequest();
        r1.setUserAccountId(7L);
        r1.setNewUserName("newUserNameTest");

        when(userAccountUpdateService.updateUserAccountUserName(
                anyLong(),
                anyString()
        )).thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullListMap(userAccountService.updateUserAccountUserName(
                List.of(r1)
        ));

        verify(userAccountUpdateService)
                .updateUserAccountUserName(anyLong(), anyString());
    }

    @Test
    void update_user_account_password_test() {
        UpdateUserAccountPasswordRequest r1 = new UpdateUserAccountPasswordRequest();
        r1.setUserAccountPasswordUpdateDTO(UserAccountObjectTemplate.getUserAccountPasswordUpdateDTO());

        when(userAccountUpdateService.updateUserAccountPassword(any(UserAccountPasswordUpdateDTO.class)))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        assertNotNull(userAccountService.updateUserAccountPassword(
                r1
        ));

        verify(userAccountUpdateService)
                .updateUserAccountPassword(any(UserAccountPasswordUpdateDTO.class));
    }


    @Test
    void forced_update_user_account_password_test() {
        ForcedUpdateUserAccountPasswordRequest r1 = new ForcedUpdateUserAccountPasswordRequest();
        r1.setUserAccountId(7L);
        r1.setForcedPassword("testForcedPassword");

        when(userAccountUpdateService.forcedUpdateUserAccountPassword(anyLong(), anyString()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullListMap(userAccountService.forcedUpdateUserAccountPassword(
                List.of(r1)
        ));

        verify(userAccountUpdateService)
                .forcedUpdateUserAccountPassword(anyLong(), anyString());

    }

    @Test
    void update_user_account_access_level_test() {
        UpdateUserAccountAccessLevelRequest r1 = new UpdateUserAccountAccessLevelRequest();
        r1.setUserAccountId(7L);
        r1.setAccessLevel(AccessLevel.EMPLOYEE);

        when(userAccountUpdateService.updateUserAccountAccessLevel(
                anyLong(), any(AccessLevel.class)
        )).thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullListMap(userAccountService.updateUserAccountAccessLevel(
                List.of(r1)
        ));

        verify(userAccountUpdateService)
                .updateUserAccountAccessLevel(anyLong(), any(AccessLevel.class));
    }

    @Test
    void set_user_account_pin_test() {
        SetUserAccountPinRequest r1 = new SetUserAccountPinRequest();
        r1.setUserAccountPinCreateDTO(UserAccountObjectTemplate.getUserAccountPinCreateDTO());

        when(userAccountUpdateService.setUserAccountPin(any(UserAccountPinCreateDTO.class)))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        assertNotNull(userAccountService.setUserAccountPin(r1));

        verify(userAccountUpdateService)
                .setUserAccountPin(any(UserAccountPinCreateDTO.class));
    }

    @Test
    void update_user_account_pin_test() {
        UpdateUserAccountPinRequest r1 = new UpdateUserAccountPinRequest();
        r1.setUserAccountPinUpdateDTO(UserAccountObjectTemplate.getUserAccountPinUpdateDTO());

        when(userAccountUpdateService.updateUserAccountPin(any(UserAccountPinUpdateDTO.class)))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        assertNotNull(userAccountService.updateUserAccountPin(r1));

        verify(userAccountUpdateService)
                .updateUserAccountPin(any(UserAccountPinUpdateDTO.class));
    }

    @Test
    void forced_remove_user_account_pin_test() {
        UserAccountIdRequest r1 = new UserAccountIdRequest();
        r1.setUserAccountId(7L);

        when(userAccountUpdateService.forcedRemoveUserAccountPin(anyLong()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullListMap(userAccountService.forcedRemoveUserAccountPin(
                List.of(r1)
        ));

        verify(userAccountUpdateService)
                .forcedRemoveUserAccountPin(anyLong());
    }

}
