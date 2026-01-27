package com.project.application.employee.service.implement;

import com.project.core.enumlist.*;
import com.project.application.department.service.util.DepartmentFinderService;
import com.project.application.employee.EmployeeManager;
import com.project.application.employee.service.EmployeeUpdateService;
import com.project.application.employee.service.util.EmployeeAuditService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.application.salaryhistory.service.SalaryHistoryCreateService;
import com.project.application.system.CurrentUserService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employee.EmployeeCommonInfoUpdateDTO;
import com.project.api.dto.employee.EmployeeInternalInfoUpdateDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.model.Employee;
import com.project.core.record.EmployeeCommonField;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Service
public class EmployeeUpdateServiceImpl implements EmployeeUpdateService {
    private final EmployeeFinderService employeeFinderService;
    private final EmployeeValidatorService employeeValidatorService;
    private final DepartmentFinderService departmentFinderService;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmployeeManager employeeManager;
    private final SalaryHistoryCreateService salaryHistoryCreateService;
    private final CurrentUserService currentUserService;
    private final EmployeeAuditService employeeAuditService;

    public EmployeeUpdateServiceImpl(EmployeeFinderService employeeFinderService,
                                     EmployeeValidatorService employeeValidatorService,
                                     DepartmentFinderService departmentFinderService,
                                     EmploymentContractValidatorService employmentContractValidatorService,
                                     EmployeeManager employeeManager,
                                     SalaryHistoryCreateService salaryHistoryCreateService,
                                     CurrentUserService currentUserService,
                                     EmployeeAuditService employeeAuditService) {
        this.employeeFinderService = employeeFinderService;
        this.employeeValidatorService = employeeValidatorService;
        this.departmentFinderService = departmentFinderService;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employeeManager = employeeManager;
        this.salaryHistoryCreateService = salaryHistoryCreateService;
        this.currentUserService = currentUserService;
        this.employeeAuditService = employeeAuditService;
    }









    @Override
    @Audit(action = "UPDATE_EMPLOYEE_ROLE",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeRole(@TargetAuditId final Long employeeId,
                                                  final Role role) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        employeeValidatorService.protectDefaultAdmin(employee);

        employeeValidatorService.validateRoleEnum(role, employee);



        return employeeManager.executeEmployeeUpdate(employee,
                role,
                e -> e.changeRole(role),
                "role");

    }

    @Override
    @Audit(action = "UPDATE_EMPLOYEE_HIREDATE",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> intentionalUpdateEmployeeHireDate(@TargetAuditId final Long employeeId,
                                                      final LocalDate newHireDate) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        employeeValidatorService.validateEmployeeHireDate(employee.getDateOfBirth(),
                newHireDate);

        return employeeManager.executeEmployeeUpdate(employee,
                newHireDate,
                e -> e.changeHireDate(newHireDate),
                "hire date");

    }

    @Override
    @Audit(action = "UPDATE_EMPLOYEE_MANAGER",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeManager(@TargetAuditId final Long employeeId,
                                                       final Long managerId) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);
        Employee manager = employeeFinderService.getActiveEmployee(managerId);

        String errMsg = "Failed to update manager for employee";

        if (employeeId.equals(managerId)) {
            throw new Forbidden(errMsg +
                    " : Cannot set the same employee as their own manager.");
        }

        if (employee.getManager() != null &&
                employee.getManager().getEmployeeId().equals(managerId)) {
            throw new Forbidden(errMsg +
                    " : " + "This employee already have mananger id of " +
                    managerId + " as their manager.");

        }
        employeeValidatorService.validateManager(manager);
        employeeValidatorService.validateManagerPattern(employeeId,
                manager);

        return employeeManager.executeEmployeeUpdate(employee,
                managerId,
                e -> e.changeManager(manager),
                "manager");

    }

    @Override
    @Audit(action = "UPDATE_EMPLOYEE_DEPARTMENT",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeDepartment(@TargetAuditId final Long employeeId,
                                                          final Long departmentId) {
        Department department = departmentFinderService.getActiveDepartment(departmentId);
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        if (employee.getDepartment() != null &&
                employee.getDepartment().getDepartmentId().equals(departmentId)) {


            throw new Forbidden("Failed to update department for employee" +
                    " : This employee already have department id of " +
                    departmentId + ".");
        }


        return employeeManager.executeEmployeeUpdate(employee,
                departmentId,
                e -> e.changeDepartment(department),
                "department");
    }


    @Override
    @Audit(action = "UPDATE_EMPLOYEE_UNASSIGNED_MANAGER",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> unassignEmployeeManager(@TargetAuditId final Long employeeId) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        if (employee.getManager() == null) {
            throw new Forbidden("Failed to unassign manager for employee" +
                    " : This employee already have unassigned manager.");
        }

       return employeeManager.executeEmployeeUpdate(employee,
               "Unassigned manager",
               e -> e.changeManager(null),
               "manager");

    }

    @Override
    @Audit(action = "UPDATE_EMPLOYEE_UNASSIGNED_DEPARTMENT",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> unassignEmployeeDepartment(@TargetAuditId final Long employeeId) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        if (employee.getDepartment() == null) {
            throw new Forbidden("Failed to unassign department for employee" +
                    " : This employee already have unassigned department.");
        }

        return employeeManager.executeEmployeeUpdate(employee,
                "Unassigned department",
                e -> e.changeDepartment(null),
                "department");

    }


    @Override
    @Audit(action = "UPDATE_EMPLOYEE_PHOTO_URL",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeProfilePhotoUrl(@TargetAuditId final Long employeeId,
                                                             final String newProfileUrl) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        EmployeeCommonField employeeCommonField = new EmployeeCommonField(null,
                null,
                null,
                null,
                null,
                newProfileUrl);

        employeeValidatorService.findConflicts(employeeCommonField);

        return employeeManager.executeEmployeeUpdate(employee,
                newProfileUrl,
                e -> e.changeProfilePhotoUrl(newProfileUrl),
                "profile url");
    }


    @Override
    @Audit(action = "UPDATE_EMPLOYEE_SALARY",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeSalary(@TargetAuditId final Long employeeId,
                                                    final BigDecimal newSalary,
                                                    final String optionalNote) {
        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        BigDecimal oldSalary = employee.getSalary();

        employeeValidatorService.validateOldSalaryNewSalary(
                oldSalary,
                newSalary
        );

        salaryHistoryCreateService.createSalaryHistory(
                employeeId,
                employee,
                oldSalary,
                newSalary,
                optionalNote
        );

       return employeeManager.executeEmployeeUpdate(employee,
               newSalary,
               e -> e.changeSalary(newSalary),
               "salary");

    }

    @Override
    @Audit(action = "UPDATE_EMPLOYEE_EMPLOYMENT_STATUS",
            targetTable = AuditLogTargetTables.Employee)
    public Map<String, Object> updateEmployeeEmploymentStatus(@TargetAuditId final Long employeeId,
                                                              final EmploymentStatus employmentStatus) {
        String errMsg = "Failed to update employment status for employee";

        if (employmentStatus == EmploymentStatus.TERMINATED) {
            throw new Forbidden(errMsg +
                    " : Cannot use TERMINATED status in this method.");
        }

        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        employeeValidatorService.validateEmploymentStatusEnum(employmentStatus, employee);

        if (employee.getEmploymentStatus() == employmentStatus) {

            throw new Forbidden(errMsg +
                    " : " + "This employee id of " + employeeId +
                    " already have this employment status.");

        }

        return employeeManager.executeEmployeeUpdate(employee,
                employmentStatus,
                e -> e.changeEmploymentStatus(employmentStatus),
                "employment status");



    }


    @Override
    public EmployeePrivateReadOnlyDTO updateEmployeeInfo(final EmployeeCommonInfoUpdateDTO employeeCommonInfoUpdateDTO) {

        String email = employeeCommonInfoUpdateDTO.getEmail();
        String phone = employeeCommonInfoUpdateDTO.getPhone();
        String address = employeeCommonInfoUpdateDTO.getAddress();
        Gender gender = employeeCommonInfoUpdateDTO.getGender();
        LocalDate dateOfBirth = employeeCommonInfoUpdateDTO.getDateOfBirth();

        EmployeeCommonField employeeCommonField = new EmployeeCommonField(
                phone,
                email,
                null,
                null,
                null,
                null);

        employeeValidatorService.findConflicts(employeeCommonField);

        Long currentEmployeeId = currentUserService.getCurrentLoggedEmployeeId();

        Employee employee = employeeFinderService.getActiveEmployee(
                currentEmployeeId
        );


        if (email != null) {employee.changeEmail(email);}

        if (phone != null) {employee.changePhone(phone);}

        if (address != null) {employee.changeAddress(address);}

        if (gender != null) {
            employeeValidatorService.validateGenderEnum(gender);
            employee.changeGender(gender);
        }

        if (dateOfBirth != null) {
            employeeValidatorService.validateEmployeeDateOfBirth(dateOfBirth);
            employeeValidatorService.validateEmployeeHireDate(dateOfBirth,
                    employee.getHireDate());
            employee.changeDateOfBirth(dateOfBirth);
        }

        employeeAuditService.logUpdate(currentEmployeeId);

        return employeeManager.saveAndGetDTO(employee,
                "Updated employee id of " + currentEmployeeId + ".",
                EmployeePrivateReadOnlyDTO.class);


    }


    @Override
    @Audit(action = "UPDATE_EMPLOYEE_INTERNAL_INFO",
            targetTable = AuditLogTargetTables.Employee)
    public EmployeeInternalReadOnlyDTO updateEmployeeInternalInfo(@TargetAuditId final Long employeeId,
                                                                  final EmployeeInternalInfoUpdateDTO employeeInternalInfoUpdateDTO) {
        String firstName = employeeInternalInfoUpdateDTO.getFirstName();
        String lastName = employeeInternalInfoUpdateDTO.getLastName();
        String nationalId = employeeInternalInfoUpdateDTO.getNationalId();
        String jobTitle = employeeInternalInfoUpdateDTO.getJobTitle();
        ContractType employmentType = employeeInternalInfoUpdateDTO.getEmploymentType();
        SalaryType salaryType = employeeInternalInfoUpdateDTO.getSalaryType();
        String bankAccountNumber = employeeInternalInfoUpdateDTO.getBankAccountNumber();
        String taxIdNumber = employeeInternalInfoUpdateDTO.getTaxIdNumber();


        EmployeeCommonField employeeCommonField = new EmployeeCommonField(
                null,
            null,
                nationalId,
                bankAccountNumber,
                taxIdNumber,
                null
        );
        employeeValidatorService.findConflicts(employeeCommonField);


        Employee employee = employeeFinderService.getActiveEmployee(employeeId);


        if (firstName != null) {employee.changeFirstName(firstName);}

        if (lastName != null) {employee.changeLastName(lastName);}

        if (nationalId != null) {employee.changeNationalId(nationalId);}

        if (jobTitle != null) {employee.changeJobTitle(jobTitle);}

        if (employmentType != null) {
            employmentContractValidatorService.validateContractTypeEnum(employmentType, null);
            employee.changeEmploymentType(employmentType);
        }

        if (salaryType != null) {
            employeeValidatorService.validateSalaryTypeEnum(salaryType, null);
            employee.changeSalaryType(salaryType);
        }

        if (bankAccountNumber != null) {employee.changeBankAccountNumber(bankAccountNumber);}


        if (taxIdNumber != null) {employee.changeTaxIdNumber(taxIdNumber);}


        return employeeManager.saveAndGetDTO(employee,
                "Updated employee id " + employeeId +
                        " internal data.",
                EmployeeInternalReadOnlyDTO.class);
    }









}
