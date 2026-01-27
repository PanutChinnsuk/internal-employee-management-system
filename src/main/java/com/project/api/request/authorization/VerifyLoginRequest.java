package com.project.api.request.authorization;

import jakarta.validation.constraints.NotBlank;

public class VerifyLoginRequest {
    @NotBlank
    private String code;


    public VerifyLoginRequest() {
        super();
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
