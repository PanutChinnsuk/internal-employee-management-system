package com.project.api.request.authorization;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.Pin;


public class VerifyPinRequest {
    @Pin
    private String pin;

    public VerifyPinRequest() {
        super();
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getPin() {
        return pin;
    }
}
