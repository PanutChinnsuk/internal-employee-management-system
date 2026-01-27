package com.project.api.dto.useraccount;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.EnglishAndNumber;
import jakarta.validation.constraints.*;


public class UserAccountCreateDTO {


    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotBlank
    @Size(min = 5, max = 100)
    private String userName;

    @EnglishAndNumber
    private String unhashedPassword;

    @EnglishAndNumber
    private String confirmedPassword;



    public UserAccountCreateDTO() {
        super();
    }





    public String getUserName() {
        return userName;
    }



    public Long getEmployeeId() {
        return employeeId;
    }


    public String getConfirmedPassword() {
        return confirmedPassword;
    }

    public String getUnhashedPassword() {
        return unhashedPassword;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }



    public void setUnhashedPassword(String unhashedPassword) {
        this.unhashedPassword = unhashedPassword;
    }

    public void setConfirmedPassword(String confirmedPassword) {
        this.confirmedPassword = confirmedPassword;
    }
}
