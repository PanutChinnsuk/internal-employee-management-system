package com.project.infrastructure.specification;

import com.project.core.enumlist.*;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Component
public class EmployeeSpecification {

    public Specification<Employee> findByManagerIdSpec(final Long managerId) {

        return SpecificationHelper.equal(managerId, "manager", "employeeId");
    }

    public Specification<Employee> findByJobTitle(final String jobTitle) {

        return SpecificationHelper.like(jobTitle, "jobTitle");
    }

    public Specification<Employee> findByEmploymentStatus(final EmploymentStatus employmentStatus) {
        return SpecificationHelper.equal(employmentStatus, "employmentStatus");
    }

    public Specification<Employee> findByEmploymentType(final ContractType employmentType) {

        return SpecificationHelper.equal(employmentType, "employmentType");
    }

    public Specification<Employee> findByHireDateRange(final LocalDate min,
                                                       final LocalDate max) {

        return SpecificationHelper.range(min, max, "hireDate");
    }

    public Specification<Employee> findByTerminationDateRange(final LocalDate min,
                                                              final LocalDate max) {

        return SpecificationHelper.range(min, max, "terminationDate");
    }

    public Specification<Employee> findByRegistrationDateRange(final LocalDateTime min,
                                                               final LocalDateTime max) {

        return SpecificationHelper.range(min, max, "registrationDate");
    }

    public Specification<Employee> findByUpdatedDateRange(final LocalDateTime min,
                                                          final LocalDateTime max) {
        return SpecificationHelper.range(min, max, "updatedDate");
    }

    public Specification<Employee> findByDepartmentId(final Long departmentId) {

        return SpecificationHelper.equal(departmentId, "department", "departmentId");

    }

    public Specification<Employee> findBySalaryRange(final BigDecimal min,
                                                     final BigDecimal max) {

        return SpecificationHelper.range(min, max, "salary");
    }

    public Specification<Employee> findBySalaryType(final SalaryType salaryType) {

        return SpecificationHelper.equal(salaryType, "salaryType");

    }

    public Specification<Employee> findByRole(final Role role) {

        return SpecificationHelper.equal(role, "role");

    }

    public Specification<Employee> findByFirstName(final String firstName) {
        return SpecificationHelper.like(firstName, "firstName");
    }

    public Specification<Employee> findByLastName(final String lastName) {

        return SpecificationHelper.like(lastName, "lastName");
    }

    public Specification<Employee> findByGender(final Gender gender) {

        return SpecificationHelper.equal(gender, "gender");
    }



}
