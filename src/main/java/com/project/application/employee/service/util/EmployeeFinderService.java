package com.project.application.employee.service.util;

import com.project.core.exception.NotFound;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeFinderService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeValidatorService employeeValidatorService;




    public EmployeeFinderService(EmployeeRepository employeeRepository,
                                 EmployeeValidatorService employeeValidatorService) {


        this.employeeRepository = employeeRepository;
        this.employeeValidatorService = employeeValidatorService;


    }



    public Employee quickGetEmployee(final Long employeeId) {
        return employeeRepository.findById(employeeId).
                orElseThrow(() -> new NotFound("Failed to get employee" +
                        " : Employee not found by id of " + employeeId + "."));
    }

    public Employee getActiveEmployee(final Long employeeId) {
        Employee employee = quickGetEmployee(employeeId);
        employeeValidatorService.validateEmployeeStatus(employee);
        return employee;
    }
}
