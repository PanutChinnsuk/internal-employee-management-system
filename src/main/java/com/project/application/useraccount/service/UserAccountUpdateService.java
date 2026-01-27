package com.project.application.useraccount.service;

import com.project.api.dto.useraccount.UserAccountPasswordUpdateDTO;
import com.project.api.dto.useraccount.UserAccountPinCreateDTO;
import com.project.api.dto.useraccount.UserAccountPinUpdateDTO;
import com.project.core.enumlist.AccessLevel;

import java.util.Map;

public interface UserAccountUpdateService {
    Map<String, Object> updateUserAccountUserName(Long userAccountId,
                                                  String newUserName);

    Map<String, Object> updateUserAccountPassword(UserAccountPasswordUpdateDTO userAccountPasswordUpdateDTO);

    Map<String, Object> forcedUpdateUserAccountPassword(Long userAccountId,
                                                        String forcedPassword);

    Map<String, Object> updateUserAccountAccessLevel(Long userAccountId,
                                                     AccessLevel accessLevel);

    Map<String, Object> updateUserAccountPin(UserAccountPinUpdateDTO
                                                     userAccountPinUpdateDTO);

    Map<String, Object> setUserAccountPin(UserAccountPinCreateDTO
                                                  userAccountPinCreateDTO);

    Map<String, Object> forcedRemoveUserAccountPin(Long userAccountId);

}
