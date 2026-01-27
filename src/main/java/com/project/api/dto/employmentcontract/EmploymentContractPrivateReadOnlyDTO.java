package com.project.api.dto.employmentcontract;

import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;

import java.time.LocalDate;


public class EmploymentContractPrivateReadOnlyDTO {

    private Long contractId;


    private String employeeFullName;



    private ContractType contractType;


    private ContractStatus contractStatus;


    private LocalDate startDate;


    private LocalDate endDate;


    public EmploymentContractPrivateReadOnlyDTO() {
        super();
    }

    public void setContractType(ContractType contractType) {
        this.contractType = contractType;
    }

    public void setContractStatus(ContractStatus contractStatus) {
        this.contractStatus = contractStatus;
    }

    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEmployeeFullName(String employeFullName) {
        this.employeeFullName = employeFullName;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public ContractStatus getContractStatus() {
        return contractStatus;
    }

    public Long getContractId() {
        return contractId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }
}
