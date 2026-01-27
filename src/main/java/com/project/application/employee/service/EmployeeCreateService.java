package com.project.application.employee.service;

import com.project.api.dto.employee.EmployeeCreateDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;

public interface EmployeeCreateService {
    EmployeeInternalReadOnlyDTO createEmployee(EmployeeCreateDTO employeeCreateDTO);

}
