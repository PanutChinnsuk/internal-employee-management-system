package com.project.api.dto.filter;

import com.project.core.enumlist.*;
import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class EmployeeFilterDTO {
    @NotBlankIfPresent
    private String firstName;

    @NotBlankIfPresent
    private String lastName;

    private Gender gender;

    @NotBlankIfPresent
    private String jobTitle;

    private ContractType employmentType;
    private EmploymentStatus employmentStatus;

    private LocalDate hireDateMin;
    private LocalDate hireDateMax;

    private LocalDate terminationDateMin;
    private LocalDate terminationDateMax;

    @PositiveOrZero
    private Long managerId;

    @PositiveOrZero
    private Long departmentId;

    @PositiveOrZero
    private BigDecimal salaryMin;

    @PositiveOrZero
    private BigDecimal salaryMax;

    private SalaryType salaryType;

    private Role role;

    private LocalDateTime registrationDateMin;
    private LocalDateTime registrationDateMax;

    private LocalDateTime updatedDateMin;
    private LocalDateTime updatedDateMax;

    public EmployeeFilterDTO() {
        super();
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setEmploymentType(ContractType employmentType) {
        this.employmentType = employmentType;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSalaryType(SalaryType salaryType) {
        this.salaryType = salaryType;
    }

    public void setEmploymentStatus(EmploymentStatus employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public void setHireDateMax(LocalDate hireDateMax) {
        this.hireDateMax = hireDateMax;
    }

    public void setHireDateMin(LocalDate hireDateMin) {
        this.hireDateMin = hireDateMin;
    }

    public void setRegistrationDateMax(LocalDateTime registrationDateMax) {
        this.registrationDateMax = registrationDateMax;
    }

    public void setRegistrationDateMin(LocalDateTime registrationDateMin) {
        this.registrationDateMin = registrationDateMin;
    }

    public void setSalaryMax(BigDecimal salaryMax) {
        this.salaryMax = salaryMax;
    }

    public void setSalaryMin(BigDecimal salaryMin) {
        this.salaryMin = salaryMin;
    }

    public void setTerminationDateMax(LocalDate terminationDateMax) {
        this.terminationDateMax = terminationDateMax;
    }

    public void setTerminationDateMin(LocalDate terminationDateMin) {
        this.terminationDateMin = terminationDateMin;
    }

    public void setUpdatedDateMax(LocalDateTime updatedDateMax) {
        this.updatedDateMax = updatedDateMax;
    }

    public void setUpdatedDateMin(LocalDateTime updatedDateMin) {
        this.updatedDateMin = updatedDateMin;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public SalaryType getSalaryType() {
        return salaryType;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public Long getManagerId() {
        return managerId;
    }

    public String getLastName() {
        return lastName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getFirstName() {
        return firstName;
    }

    public Gender getGender() {
        return gender;
    }

    public ContractType getEmploymentType() {
        return employmentType;
    }

    public Role getRole() {
        return role;
    }

    public BigDecimal getSalaryMax() {
        return salaryMax;
    }

    public BigDecimal getSalaryMin() {
        return salaryMin;
    }

    public LocalDate getHireDateMax() {
        return hireDateMax;
    }

    public LocalDate getHireDateMin() {
        return hireDateMin;
    }

    public LocalDate getTerminationDateMax() {
        return terminationDateMax;
    }

    public LocalDate getTerminationDateMin() {
        return terminationDateMin;
    }

    public LocalDateTime getRegistrationDateMax() {
        return registrationDateMax;
    }

    public LocalDateTime getRegistrationDateMin() {
        return registrationDateMin;
    }

    public LocalDateTime getUpdatedDateMax() {
        return updatedDateMax;
    }

    public LocalDateTime getUpdatedDateMin() {
        return updatedDateMin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeFilterDTO that = (EmployeeFilterDTO) o;
        return Objects.equals(firstName, that.firstName) &&
                Objects.equals(lastName, that.lastName) &&
                gender == that.gender &&
                Objects.equals(jobTitle, that.jobTitle) &&
                employmentType == that.employmentType &&
                employmentStatus == that.employmentStatus &&
                Objects.equals(hireDateMin, that.hireDateMin) &&
                Objects.equals(hireDateMax, that.hireDateMax) &&
                Objects.equals(terminationDateMin, that.terminationDateMin) &&
                Objects.equals(terminationDateMax, that.terminationDateMax) &&
                Objects.equals(managerId, that.managerId) &&
                Objects.equals(departmentId, that.departmentId) &&
                Objects.equals(salaryMin, that.salaryMin) &&
                Objects.equals(salaryMax, that.salaryMax) &&
                salaryType == that.salaryType &&
                role == that.role &&
                Objects.equals(registrationDateMin, that.registrationDateMin) &&
                Objects.equals(registrationDateMax, that.registrationDateMax) &&
                Objects.equals(updatedDateMin, that.updatedDateMin) &&
                Objects.equals(updatedDateMax, that.updatedDateMax);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                firstName,
                lastName,
                gender,
                jobTitle,
                employmentType,
                employmentStatus,
                hireDateMin,
                hireDateMax,
                terminationDateMin,
                terminationDateMax,
                managerId,
                departmentId,
                salaryMin,
                salaryMax,
                salaryType,
                role,
                registrationDateMin,
                registrationDateMax,
                updatedDateMin,
                updatedDateMax
        );
    }

}
