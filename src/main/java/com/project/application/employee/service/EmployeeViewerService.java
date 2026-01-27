package com.project.application.employee.service;

import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.api.dto.filter.EmployeeFilterDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface EmployeeViewerService {
    Page<EmployeeInternalReadOnlyDTO> employeeViewer(Pageable pageable, EmployeeFilterDTO filter);

    Map<String, Map<String, Object>> viewEmployeeByTopSalary(Integer orderingAmount);

    Map<String, Map<String, Object>> viewEmployeeByBottomSalary(Integer orderingAmount);

    Page<EmployeeInternalReadOnlyDTO> viewAllEmployee(Pageable pageable);

    EmployeeInternalReadOnlyDTO viewEmployeeById(Long employeeId);

    EmployeePrivateReadOnlyDTO viewCurrentLoggedEmployee(Long currentEmployeeId);

    EmployeePrivateReadOnlyDTO viewCurrentManagerOfLoggedEmployee(Long currentEmployeeId);

}
