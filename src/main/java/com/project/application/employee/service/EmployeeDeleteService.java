package com.project.application.employee.service;

import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;

public interface EmployeeDeleteService {
    EmployeeInternalReadOnlyDTO deleteEmployee(Long employeeId);

}
