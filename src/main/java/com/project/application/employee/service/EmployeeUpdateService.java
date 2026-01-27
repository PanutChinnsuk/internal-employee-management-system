package com.project.application.employee.service;

import com.project.api.dto.employee.EmployeeCommonInfoUpdateDTO;
import com.project.api.dto.employee.EmployeeInternalInfoUpdateDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.enumlist.Role;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public interface EmployeeUpdateService {
    Map<String, Object> updateEmployeeRole(Long employeeId, Role role);

    Map<String, Object> intentionalUpdateEmployeeHireDate(Long employeeId, LocalDate newHireDate);

    Map<String, Object> updateEmployeeManager(Long employeeId, Long managerId);

    Map<String, Object> updateEmployeeDepartment(Long employeeId, Long departmentId);

    Map<String, Object> unassignEmployeeManager(Long employeeId);

    Map<String, Object> unassignEmployeeDepartment(Long employeeId);

    Map<String, Object> updateEmployeeProfilePhotoUrl(Long employeeId, String newProfileUrl);

    Map<String, Object> updateEmployeeSalary(Long employeeId, BigDecimal newSalary, String optionalNote);

    Map<String, Object> updateEmployeeEmploymentStatus(Long employeeId, EmploymentStatus employmentStatus);

    EmployeePrivateReadOnlyDTO updateEmployeeInfo(EmployeeCommonInfoUpdateDTO employeeCommonInfoUpdateDTO);

    EmployeeInternalReadOnlyDTO updateEmployeeInternalInfo(Long employeeId, EmployeeInternalInfoUpdateDTO employeeInternalInfoUpdateDTO);

}
