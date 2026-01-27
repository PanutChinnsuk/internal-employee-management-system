package com.project.api.request.authorization;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank
    private String accountUserName;

    @NotBlank
    private String accountUserPassword;


    public LoginRequest() {
        super();
    }

    public void setAccountUserName(String accountUserName) {
        this.accountUserName = accountUserName;
    }

    public void setAccountUserPassword(String accountUserPassword) {
        this.accountUserPassword = accountUserPassword;
    }

    public String getAccountUserName() {
        return accountUserName;
    }

    public String getAccountUserPassword() {
        return accountUserPassword;
    }
}
