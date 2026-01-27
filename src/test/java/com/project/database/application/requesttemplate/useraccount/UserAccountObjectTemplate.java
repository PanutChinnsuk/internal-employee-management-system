package com.project.database.application.requesttemplate.useraccount;

import com.project.api.dto.useraccount.*;

public final class UserAccountObjectTemplate {

    public static final UserAccountCreateDTO getUserAccountCreateDTO(Long forWho,
                                                                     String uName,
                                                                     String uhP,
                                                                     String conP) {
        UserAccountCreateDTO dto = new UserAccountCreateDTO();
        dto.setEmployeeId(forWho);
        dto.setUserName(uName);
        dto.setUnhashedPassword(uhP);
        dto.setConfirmedPassword(conP);


        return dto;
    }

    public static UserAccountPasswordUpdateDTO getUserAccountPasswordUpdateDTO() {
        UserAccountPasswordUpdateDTO dto = new UserAccountPasswordUpdateDTO();
        dto.setNewPassword("tp2222");
        dto.setOldPassword("tp3333");

        return dto;

    }

    public static final UserAccountPinCreateDTO getUserAccountPinCreateDTO() {
        UserAccountPinCreateDTO dto = new UserAccountPinCreateDTO();
        dto.setUnhashedPin("123456");
        dto.setConfirmedPin("123456");

        return dto;
    }

    public static final UserAccountPinUpdateDTO getUserAccountPinUpdateDTO() {
        UserAccountPinUpdateDTO dto = new UserAccountPinUpdateDTO();
        dto.setNewPin("123457");
        dto.setOldPin("123456");

        return dto;
    }

    public static final UserAccountInternalReadOnlyDTO getUserAccountInternalDTO() {
        return new UserAccountInternalReadOnlyDTO();
    }

    public static final UserAccountPrivateReadOnlyDTO getUserAccountPrivateDTO() {
        return new UserAccountPrivateReadOnlyDTO();
    }

}
