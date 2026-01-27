package com.project.api.dto.useraccount;

import com.project.core.enumlist.AccessLevel;

import java.time.LocalDateTime;


public class UserAccountInternalReadOnlyDTO {

    private Long userId;


    private Long employeeId;

    private String employeeFullName;


    private String userName;


    private AccessLevel accessLevel;


    private Boolean isActive;


    private LocalDateTime lastLogin;

    public UserAccountInternalReadOnlyDTO() {
        super();
    }



    public Long getUserId() {
        return userId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public String getUserName() {
        return userName;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }


}
