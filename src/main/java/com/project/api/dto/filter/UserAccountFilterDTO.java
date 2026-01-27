package com.project.api.dto.filter;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import com.project.core.enumlist.AccessLevel;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.Objects;

public class UserAccountFilterDTO {
    @PositiveOrZero
    private Long employeeId;

    @NotBlankIfPresent
    private String userName;

    private AccessLevel accessLevel;
    private Boolean isActive;


    public UserAccountFilterDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public String getUserName() {
        return userName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserAccountFilterDTO that = (UserAccountFilterDTO) o;
        return Objects.equals(employeeId, that.employeeId) &&
                Objects.equals(userName, that.userName) &&
                accessLevel == that.accessLevel &&
                Objects.equals(isActive, that.isActive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, userName, accessLevel, isActive);
    }
}
