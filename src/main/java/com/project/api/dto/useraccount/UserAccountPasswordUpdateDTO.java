package com.project.api.dto.useraccount;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.EnglishAndNumber;

public class UserAccountPasswordUpdateDTO {





    @EnglishAndNumber
    private String newPassword;

    @EnglishAndNumber
    private String oldPassword;



    public UserAccountPasswordUpdateDTO() {
        super();
    }




    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }


    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }



    public String getOldPassword() {
        return oldPassword;
    }
}
