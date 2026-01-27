package com.project.api.dto.useraccount;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.Pin;

public class UserAccountPinCreateDTO {

    @Pin
    private String unhashedPin;

    @Pin
    private String confirmedPin;

    public UserAccountPinCreateDTO() {

    }

    public void setConfirmedPin(String confirmedPin) {
        this.confirmedPin = confirmedPin;
    }

    public void setUnhashedPin(String unhashedPin) {
        this.unhashedPin = unhashedPin;
    }

    public String getConfirmedPin() {
        return confirmedPin;
    }

    public String getUnhashedPin() {
        return unhashedPin;
    }
}
