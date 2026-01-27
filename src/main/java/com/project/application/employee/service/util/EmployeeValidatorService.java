package com.project.application.employee.service.util;

import com.project.core.enumlist.EmploymentStatus;
import com.project.core.enumlist.Gender;
import com.project.core.enumlist.Role;
import com.project.core.enumlist.SalaryType;
import com.project.core.exception.Conflict;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.model.Employee;
import com.project.core.record.EmployeeCommonField;
import com.project.infrastructure.repository.EmployeeRepository;
import com.project.core.genericvalidation.EnumValidation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeValidatorService {

    private final EmployeeRepository employeeRepository;



    public EmployeeValidatorService(EmployeeRepository employeeRepository) {


        this.employeeRepository = employeeRepository;


    }

    @Value("${setting.age-minimum}")
    private int COMPANY_AGE_MINIMUM;




    public void validateEmployeeStatus(final Employee employee) {
        if (employee.getTerminationDate() != null &&
                employee.getEmploymentStatus() == EmploymentStatus.TERMINATED) {

            throw new Forbidden("This employee is terminated, Further action applied or" +
                    " by this employee is not allowed.");
        }
    }


    public void validateManager(final Employee employee) {
        if (employee.getRole() != Role.MANAGER) {
            throw new Forbidden("Claimed employee is not a manager.");
        }
    }




    public void findConflicts(final EmployeeCommonField employeeCommonField) {
        String phone = employeeCommonField.phone();
        String email = employeeCommonField.email();
        String nationalId = employeeCommonField.nationalId();
        String bankAccountNumber = employeeCommonField.bankAccountNumber();
        String taxIdNumber = employeeCommonField.taxIdNumber();
        String profilePhotoUrl = employeeCommonField.profilePhotoUrl();

        List<Employee> conflicts = employeeRepository.findConflicts(phone, email, nationalId,
                bankAccountNumber, taxIdNumber, profilePhotoUrl);

        Map<String, Object> errorList = conflicts.stream().filter(
                e -> (GenericHelper.isStringMatched(phone, e.getPhone())) ||
                        (GenericHelper.isStringMatched(email, e.getEmail())) ||
                        (GenericHelper.isStringMatched(nationalId, e.getNationalId())) ||
                        (GenericHelper.isStringMatched(bankAccountNumber, e.getBankAccountNumber())) ||
                        (GenericHelper.isStringMatched(taxIdNumber, e.getTaxIdNumber())) ||
                        (GenericHelper.isStringMatched(profilePhotoUrl, e.getProfilePhotoUrl()))
        ).collect(Collectors.toMap(
            e -> "Employee id " + e.getEmployeeId(),
            e -> {
                List<String> conflictList = new ArrayList<>();
                if (GenericHelper.isStringMatched(phone, e.getPhone()))
                {conflictList.add("Already have this phone.");}

                if (GenericHelper.isStringMatched(email, e.getEmail()))
                {conflictList.add("Already have this email.");}

                if (GenericHelper.isStringMatched(nationalId, e.getNationalId()))
                {conflictList.add("Already have this nationalId.");}

                if (GenericHelper.isStringMatched(bankAccountNumber, e.getBankAccountNumber()))
                {conflictList.add("Already have this bankAccountNumber.");}

                if (GenericHelper.isStringMatched(taxIdNumber, e.getTaxIdNumber()))
                {conflictList.add("Already have this taxIdNumber.");}

                if (GenericHelper.isStringMatched(profilePhotoUrl, e.getProfilePhotoUrl()))
                {conflictList.add("Already have this profilePhotoUrl.");}

                return conflictList;
            },
                (a, b) -> a
        ));



        if (!errorList.isEmpty()) {

            throw new Conflict("Invalid fields."
                    , errorList);
        }


    }

    public void protectDefaultAdmin(final Employee employee) {
        if ("CODE_SUPER_ADMIN".equals(employee.getFirstName()) ||
                employee.getEmployeeId() == 16L) {
            throw new Forbidden("Default admin employee cannot be applied by any change.");
        }
    }

    public void validateEmployeeDateOfBirth(final LocalDate dateOfBirth) {
        if (dateOfBirth.isAfter(LocalDate.now())) {
            throw new Invalidation("dateOfBirth cannot be in the future.");
        }
    }

    public void validateEmployeeHireDate(final LocalDate dateOfBirth,
                                         final LocalDate hireDate) {
        if (dateOfBirth.isAfter(hireDate)) {
            throw new Invalidation("dateOfBirth cannot be after hireDate.");
        }

        int period = Period.between(dateOfBirth,
                hireDate).getYears();

        if (period < COMPANY_AGE_MINIMUM) {
            throw new Forbidden("Employee age is too young(<18)");
        }
    }

    public void validateOldSalaryNewSalary(final BigDecimal oldSalary,
                                           final BigDecimal newSalary) {
        if (oldSalary.compareTo(newSalary) == 0) {
            throw new Invalidation("This employee is already have this salary");
        }
    }



    public void validateSalaryTypeEnum(final SalaryType salaryType,
                                       final Employee employee) {
        if (!EnumValidation
                .isGlobalEnumValid(salaryType, EnumValidation
                        .allowedSalaryType)) {
           throw new Invalidation("salaryType is invalid.");
        }
        if (employee != null) {
            if (salaryType == employee.getSalaryType()) {
                Map<String, Object> errList = new HashMap<>();
                errList.put("Employee id " + employee.getEmployeeId(),
                        "Already have this salaryType.");
                throw new Conflict("employee already has this salaryType.",
                        errList);
            }
        }

    }


    public void validateEmploymentStatusEnum(final EmploymentStatus employmentStatus,
                                             final Employee employee) {
        if (!EnumValidation
                .isGlobalEnumValid(employmentStatus, EnumValidation
                        .allowedEmploymentStatus)) {
            throw new Invalidation("employmentStatus is invalid.");
        }

        if (employee != null) {
            if (employee.getEmploymentStatus() == employmentStatus) {
                Map<String, Object> errList = new HashMap<>();
                errList.put("Employee id " + employee.getEmployeeId(),
                        "Already have this employmentStatus.");
                throw new Conflict("employee already has this employmentStatus.",
                        errList);

            }
        }
    }

    public void validateGenderEnum(final Gender gender) {
        if (!EnumValidation
                .isGlobalEnumValid(gender, EnumValidation
                        .allowedGender)) {
            throw new Invalidation("gender is invalid.");
        }

    }


    public void validateRoleEnum(final Role role,
                                 final Employee employee) {
        if (!EnumValidation
                .isGlobalEnumValid(role, EnumValidation
                        .allowedRole)) {
            throw new Invalidation("role is invalid.");
        }
        if (employee != null) {
            if (role == employee.getRole()) {
                Map<String, Object> errList = new HashMap<>();
                errList.put("Employee id " + employee.getEmployeeId(),
                        "Already have this role.");
                throw new Conflict("employee already has this role.",
                        errList);
            }
        }

    }


    public void validateManagerPattern(final Long employeeId,
                                       final Employee manager) {
        Employee current = manager;
        while (current != null) {
            if (current.getEmployeeId().equals(employeeId)) {
                throw new Forbidden("circular manager assignment pattern.");
            }

            current = current.getManager();

        }

    }






}
