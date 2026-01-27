package com.project.infrastructure.config.mapper;

import com.project.infrastructure.model.Employee;

public final class ConverterHelper {
    public static final String getEmployeeFullName(final Employee employee) {
        return employee.getFirstName() + " " + employee.getLastName();
    }

}
