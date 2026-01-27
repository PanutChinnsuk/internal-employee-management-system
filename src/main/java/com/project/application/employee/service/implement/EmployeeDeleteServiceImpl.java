package com.project.application.employee.service.implement;

import com.project.application.employee.EmployeeManager;
import com.project.application.employee.service.EmployeeDeleteService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.enumlist.Role;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class EmployeeDeleteServiceImpl implements EmployeeDeleteService {
    private final EmployeeFinderService employeeFinderService;
    private final EmployeeManager employeeManager;
    private final EmployeeValidatorService employeeValidatorService;

    public EmployeeDeleteServiceImpl(EmployeeFinderService employeeFinderService,
                                     EmployeeManager employeeManager,
                                     EmployeeValidatorService employeeValidatorService) {
        this.employeeFinderService = employeeFinderService;
        this.employeeManager = employeeManager;
        this.employeeValidatorService = employeeValidatorService;

    }





    @Override
    @Audit(action = "DELETE_EMPLOYEE",
            targetTable = AuditLogTargetTables.Employee)
    public EmployeeInternalReadOnlyDTO deleteEmployee(@TargetAuditId final Long employeeId) {
        Employee employee = employeeFinderService.quickGetEmployee(employeeId);

        employeeValidatorService.protectDefaultAdmin(employee);

        if (employee.getRole() == Role.ADMIN &&
                employee.getEmploymentStatus() != EmploymentStatus.TERMINATED &&
                employee.getTerminationDate() == null
        ) {
            throw new Forbidden("Failed to delete employee" +
                    " : Cannot delete an admin unless they are terminated.");
        }

        if (employee.getEmploymentStatus() != EmploymentStatus.TERMINATED) {
            throw new Forbidden("Employee must be terminated" +
                    " in order to be deleted.");
        }

        EmployeeInternalReadOnlyDTO dto = employeeManager.getDTO(employee,
                EmployeeInternalReadOnlyDTO.class);

        employeeManager.deleteAndLog(employee,
                "Deleted employee id of " + employeeId + ".",
                dto);

        return dto;
    }







}
