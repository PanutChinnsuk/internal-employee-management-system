package com.project.api.dto.useraccount;


public class UserAccountPrivateReadOnlyDTO {

    private Long userId;


    private String employeeFullName;


    private String userAccountName;


    private Boolean isActive;


    public UserAccountPrivateReadOnlyDTO() {
        super();
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }



    public void setUserAccountName(String userAccountName) {
        this.userAccountName = userAccountName;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    public Boolean getIsActive() {
        return isActive;
    }



    public Long getUserId() {
        return userId;
    }



    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public String getUserAccountName() {
        return userAccountName;
    }
}
