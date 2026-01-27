package com.project.application.employee.service.implement;

import com.project.application.department.service.util.DepartmentFinderService;
import com.project.application.employee.EmployeeManager;
import com.project.application.employee.service.EmployeeCreateService;
import com.project.application.employee.service.util.EmployeeAuditService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.api.dto.employee.EmployeeCreateDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.core.enumlist.ContractType;
import com.project.core.enumlist.Gender;
import com.project.core.enumlist.SalaryType;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.model.Employee;
import com.project.core.record.EmployeeCommonField;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class EmployeeCreateServiceImpl implements EmployeeCreateService {
    private final EmployeeFinderService employeeFinderService;
    private final EmployeeValidatorService employeeValidatorService;
    private final DepartmentFinderService departmentFinderService;
    private final EmployeeManager employeeManager;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmployeeAuditService employeeAuditService;


    public EmployeeCreateServiceImpl(EmployeeFinderService employeeFinderService,
                                     EmployeeValidatorService employeeValidatorService,
                                     DepartmentFinderService departmentFinderService,
                                     EmployeeManager employeeManager,
                                     EmploymentContractValidatorService employmentContractValidatorService,
                                     EmployeeAuditService employeeAuditService) {
        this.employeeFinderService = employeeFinderService;
        this.employeeValidatorService = employeeValidatorService;
        this.departmentFinderService = departmentFinderService;
        this.employeeManager = employeeManager;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employeeAuditService = employeeAuditService;
    }







    @Override
    public EmployeeInternalReadOnlyDTO createEmployee(final EmployeeCreateDTO employeeCreateDTO) {
        String firstName = employeeCreateDTO.getFirstName();
        String lastName = employeeCreateDTO.getLastName();
        String email = employeeCreateDTO.getEmail();
        String phone = employeeCreateDTO.getPhone();
        String address = employeeCreateDTO.getAddress();
        Gender gender = employeeCreateDTO.getGender();
        LocalDate dateOfBirth = employeeCreateDTO.getDateOfBirth();
        String nationalId = employeeCreateDTO.getNationalId();
        String jobTitle = employeeCreateDTO.getJobTitle();
        ContractType employmentType = employeeCreateDTO.getEmploymentType();
        LocalDate hireDate = employeeCreateDTO.getHireDate();
        Long managerId = employeeCreateDTO.getManagerId();
        Long departmentId = employeeCreateDTO.getDepartmentId();
        BigDecimal salary = employeeCreateDTO.getSalary();
        SalaryType salaryType = employeeCreateDTO.getSalaryType();
        String bankAccountNumber = employeeCreateDTO.getBankAccountNumber();
        String taxIdNumber = employeeCreateDTO.getTaxIdNumber();
        String profilePhotoUrl = employeeCreateDTO.getProfilePhotoUrl();




        EmployeeCommonField employeeCommonField = new EmployeeCommonField(phone,
                email,
                nationalId,
                bankAccountNumber,
                taxIdNumber,
                profilePhotoUrl);


        employeeValidatorService.findConflicts(employeeCommonField);

        employmentContractValidatorService.validateContractTypeEnum(employmentType, null);

        if (salaryType != null) {employeeValidatorService.validateSalaryTypeEnum(salaryType, null);};

        employeeValidatorService.validateGenderEnum(gender);
        employeeValidatorService.validateEmployeeDateOfBirth(dateOfBirth);
        employeeValidatorService.validateEmployeeHireDate(dateOfBirth, hireDate);

        Employee thisManager = managerId == null ? null : employeeFinderService.quickGetEmployee(managerId);
        Department thisDepartment = departmentId == null ? null : departmentFinderService.quickGetDepartment(departmentId);

        Employee employee = Employee.builder()
                .firstName(firstName)
                .lastName(lastName)
                .email(email)
                .phone(phone)
                .address(address)
                .gender(gender)
                .dateOfBirth(dateOfBirth)
                .nationalId(nationalId)
                .jobTitle(jobTitle)
                .employmentType(employmentType)
                .hireDate(hireDate)
                .manager(thisManager)
                .department(thisDepartment)
                .salary(salary)
                .salaryType(salaryType)
                .bankAccountNumber(bankAccountNumber)
                .taxIdNumber(taxIdNumber)
                .profilePhotoUrl(profilePhotoUrl)
                .build();


        EmployeeInternalReadOnlyDTO saved = employeeManager.saveAndGetDTO(employee,
                "Created employee.",
                EmployeeInternalReadOnlyDTO.class);

        employeeAuditService.logCreate(saved.getEmployeeId());
        return saved;
    }







}
