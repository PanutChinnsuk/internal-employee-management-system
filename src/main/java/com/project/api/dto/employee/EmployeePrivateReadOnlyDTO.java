package com.project.api.dto.employee;

import com.project.core.enumlist.ContractType;
import com.project.core.enumlist.EmploymentStatus;

import java.time.LocalDate;


public class EmployeePrivateReadOnlyDTO {

    private Long employeeId;


    private String fullName;


    private String email;


    private String phone;


    private String jobTitle;


    private ContractType employmentType;



    private EmploymentStatus employmentStatus;


    private LocalDate hireDate;


    private String managerFullName;


    private String departmentFullName;




    public EmployeePrivateReadOnlyDTO() {
        super();
    }


    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmploymentStatus(EmploymentStatus employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setEmploymentType(ContractType employmentType) {
        this.employmentType = employmentType;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDepartmentFullName(String departmentFullName) {
        this.departmentFullName = departmentFullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setManagerFullName(String managerFullName) {
        this.managerFullName = managerFullName;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public ContractType getEmploymentType() {
        return employmentType;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public String getDepartmentFullName() {
        return departmentFullName;
    }

    public String getFullName() {
        return fullName;
    }

    public String getManagerFullName() {
        return managerFullName;
    }
}
