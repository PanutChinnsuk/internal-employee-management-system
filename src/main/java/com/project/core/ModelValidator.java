package com.project.core;

import com.project.core.enumlist.EmploymentStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.UserAccount;

public final class ModelValidator {
    public static void validateEmployeeFields(final Employee employee) {
        if (employee != null) {
            if (employee.getEmploymentStatus() == EmploymentStatus.TERMINATED) {
                throw new Forbidden("employee is terminated.");
            }
        }

    }

    public static void validateUserAccountFields(final UserAccount userAccount) {
        if (userAccount != null) {
            if (!userAccount.getIsActive() ||
                    userAccount.getEmployee().getEmploymentStatus() == EmploymentStatus.TERMINATED) {
                throw new Forbidden("user account is inactive or employee " +
                        "that belongs to this user account is terminated.");
            }
        }

    }


}
