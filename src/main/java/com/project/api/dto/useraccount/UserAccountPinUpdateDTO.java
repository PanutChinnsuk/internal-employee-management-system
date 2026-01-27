package com.project.api.dto.useraccount;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.Pin;


public class UserAccountPinUpdateDTO {

    @Pin
    private String newPin;

    @Pin
    private String oldPin;


    public UserAccountPinUpdateDTO() {

    }

    public void setNewPin(String newPin) {
        this.newPin = newPin;
    }

    public void setOldPin(String oldPin) {
        this.oldPin = oldPin;
    }

    public String getNewPin() {
        return newPin;
    }

    public String getOldPin() {
        return oldPin;
    }
}
