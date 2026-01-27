package com.project.api.dto.employee;

import com.project.core.enumlist.ContractType;
import com.project.core.enumlist.Gender;
import com.project.core.enumlist.SalaryType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;


public class EmployeeCreateDTO {


    @NotBlank
    @Size(min = 3, max = 70)
    private String firstName;

    @NotBlank
    @Size(min = 3, max = 70)
    private String lastName;

    @NotBlank
    @Email
    @Size(min = 3, max = 100)
    private String email;

    @NotBlank
    @Size(min = 3, max = 20)
    private String phone;

    @NotBlank
    @Size(min = 3, max = 100)
    private String address;

    @NotNull
    private Gender gender;

    @NotNull
    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 3, max = 100)
    private String nationalId;


    @NotBlank
    @Size(min = 3, max = 100)
    private String jobTitle;

    @NotNull
    private ContractType employmentType;



    @NotNull
    private LocalDate hireDate;




    @PositiveOrZero
    private Long managerId;

    @PositiveOrZero
    private Long departmentId;

    @NotNull
    @PositiveOrZero
    private BigDecimal salary;



    private SalaryType salaryType;

    @NotBlank
    @Size(min = 3, max = 100)
    private String bankAccountNumber;

    @NotBlank
    @Size(min = 3, max = 100)
    private String taxIdNumber;



    @NotBlank
    private String profilePhotoUrl;




    public EmployeeCreateDTO() {
        super();
    }






    public void setAddress(String address) {
        this.address = address;
    }



    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setProfilePhotoUrl(String profilePhotoUrl) {
        this.profilePhotoUrl = profilePhotoUrl;
    }


    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public void setSalaryType(SalaryType salaryType) {
        this.salaryType = salaryType;
    }

    public void setTaxIdNumber(String taxIdNumber) {
        this.taxIdNumber = taxIdNumber;
    }





    public ContractType getEmploymentType() {
        return employmentType;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public Long getManagerId() {
        return managerId;
    }



    public Gender getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }




    public SalaryType getSalaryType() {
        return salaryType;
    }

    public String getAddress() {
        return address;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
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

    public String getTaxIdNumber() {
        return taxIdNumber;
    }


}
