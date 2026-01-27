package com.project.application.employee.service;

import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;

public interface EmployeeStatusService {
    EmployeeInternalReadOnlyDTO terminateEmployee(Long employeeId);

    EmployeeInternalReadOnlyDTO unterminateEmployee(Long employeeId);

}
