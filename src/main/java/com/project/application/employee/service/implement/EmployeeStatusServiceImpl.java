package com.project.application.employee.service.implement;

import com.project.application.employee.EmployeeManager;
import com.project.application.employee.service.EmployeeStatusService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Employee;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmployeeStatusServiceImpl implements EmployeeStatusService {
    private final GlobalLogger globalLogger;
    private final EmployeeFinderService employeeFinderService;
    private final EmployeeManager employeeManager;
    private final EmployeeValidatorService employeeValidatorService;


    public EmployeeStatusServiceImpl(GlobalLogger globalLogger,
                                     EmployeeFinderService employeeFinderService,
                                     EmployeeManager employeeManager,
                                     EmployeeValidatorService employeeValidatorService
    ) {
        this.globalLogger = globalLogger;
        this.employeeFinderService = employeeFinderService;
        this.employeeManager = employeeManager;
        this.employeeValidatorService = employeeValidatorService;

    }






    @Override
    @Audit(action = "TERMINATE_EMPLOYEE",
            targetTable = AuditLogTargetTables.Employee)
    public EmployeeInternalReadOnlyDTO terminateEmployee(@TargetAuditId final Long employeeId) {
        Employee employee = employeeFinderService.quickGetEmployee(employeeId);

        employeeValidatorService.protectDefaultAdmin(employee);

        String errMsg = "Failed to terminate employee";
        EmploymentStatus terminatedStatus = EmploymentStatus.TERMINATED;

        if (employee.getEmploymentStatus() == terminatedStatus &&
        employee.getTerminationDate() != null) {
            globalLogger.globalLog(errMsg +
                    " : Employee already have terminated status.", null, false);

            throw new Forbidden(errMsg +
                    " : " + "This employee id of " + employeeId +
                    " already have terminated status.");

        }

        return employeeManager.executeEmployeeUpdate(employee,
                "Terminated employee id " +
                        employeeId + ".",
                List.of(e -> e.changeEmploymentStatus(terminatedStatus),
                        e -> e.changeTerminationDate(LocalDate.now())));
    }


    @Override
    @Audit(action = "UNTERMINATE_EMPLOYEE",
            targetTable = AuditLogTargetTables.Employee)
    public EmployeeInternalReadOnlyDTO unterminateEmployee(@TargetAuditId final Long employeeId) {
        Employee employee = employeeFinderService.quickGetEmployee(employeeId);

        String errMsg = "Failed to unterminate employee";

        if (employee.getEmploymentStatus() != EmploymentStatus.TERMINATED &&
                employee.getTerminationDate() == null) {
            globalLogger.globalLog(errMsg +
                    " : Employee don't have terminated status.", null, false);

            throw new Forbidden(errMsg +
                    " : " + "This employee id of " + employeeId +
                    " don't have terminated status.");
        }


        return employeeManager.executeEmployeeUpdate(employee,
                "Unterminated employee id " +
                        employeeId + ".",
                List.of(e -> e.changeEmploymentStatus(EmploymentStatus.ACTIVE),
                        e -> e.changeTerminationDate(null)));
    }
















}
