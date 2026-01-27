package com.project.api.dto.employee;

import com.project.core.enumlist.*;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;




public class EmployeeInternalReadOnlyDTO {

    private Long employeeId;


    private String firstName;


    private String lastName;


    private String email;


    private String phone;


    private String address;


    private Gender gender;


    private LocalDate dateOfBirth;


    private String nationalId;



    private String jobTitle;


    private ContractType employmentType;



    private EmploymentStatus employmentStatus;


    private LocalDate hireDate;



    private LocalDate terminationDate;


    private Long managerId;


    private Long departmentId;


    private BigDecimal salary;


    private SalaryType salaryType;



    private String bankAccountNumber;


    private String taxIdNumber;


    private Role role = Role.EMPLOYEE;


    private String profilePhotoUrl;


    private LocalDateTime registrationDate;




    public EmployeeInternalReadOnlyDTO() {
        super();
    }







    public Role getRole() {
        return role;
    }

    public ContractType getEmploymentType() {
        return employmentType;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public Long getManagerId() {
        return managerId;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public Gender getGender() {
        return gender;
    }

    public String getTaxIdNumber() {
        return taxIdNumber;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }



    public Long getEmployeeId() {
        return employeeId;
    }

    public SalaryType getSalaryType() {
        return salaryType;
    }

    public String getAddress() {
        return address;
    }



    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getPhone() {
        return phone;
    }

    public String getProfilePhotoUrl() {
        return profilePhotoUrl;
    }


    public void setEmploymentStatus(EmploymentStatus employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setSalaryType(SalaryType salaryType) {
        this.salaryType = salaryType;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public void setTerminationDate(LocalDate terminationDate) {
        this.terminationDate = terminationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setProfilePhotoUrl(String profilePhotoUrl) {
        this.profilePhotoUrl = profilePhotoUrl;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setEmploymentType(ContractType employmentType) {
        this.employmentType = employmentType;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTaxIdNumber(String taxIdNumber) {
        this.taxIdNumber = taxIdNumber;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }
}
