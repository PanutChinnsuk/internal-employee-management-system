package com.project.infrastructure.security.jwttoken;

import com.project.core.enumlist.AccessLevel;
import com.project.core.enumlist.EmploymentStatus;

public class AccessTokenExtracts {


    private AccessLevel accessLevel;
    private Boolean isActiveStatus;
    private EmploymentStatus employmentStatus;

    public AccessTokenExtracts(AccessLevel accessLevel,
                               Boolean isActiveStatus,
                               EmploymentStatus employmentStatus) {
        this.accessLevel = accessLevel;
        this.isActiveStatus = isActiveStatus;
        this.employmentStatus = employmentStatus;

    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public Boolean getActiveStatus() {
        return isActiveStatus;
    }


}
