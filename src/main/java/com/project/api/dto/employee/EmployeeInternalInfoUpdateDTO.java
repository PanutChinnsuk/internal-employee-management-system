package com.project.api.dto.employee;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import com.project.core.enumlist.ContractType;
import com.project.core.enumlist.SalaryType;
import jakarta.validation.constraints.Size;


public class EmployeeInternalInfoUpdateDTO {


    @Size(min = 3, max = 70)
    @NotBlankIfPresent
    private String firstName;


    @Size(min = 3, max = 70)
    @NotBlankIfPresent
    private String lastName;


    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String nationalId;

    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String jobTitle;


    private ContractType employmentType;





    private SalaryType salaryType;


    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String bankAccountNumber;


    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String taxIdNumber;










    public EmployeeInternalInfoUpdateDTO() {
        super();
    }


    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }





    public void setEmploymentType(ContractType employmentType) {
        this.employmentType = employmentType;
    }





    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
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


    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNationalId() {
        return nationalId;
    }




    public SalaryType getSalaryType() {
        return salaryType;
    }



    public String getBankAccountNumber() {
        return bankAccountNumber;
    }



    public String getJobTitle() {
        return jobTitle;
    }





    public String getTaxIdNumber() {
        return taxIdNumber;
    }


}
