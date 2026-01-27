package com.project.api.dto.employmentcontract;

import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;


import java.time.LocalDate;
import java.time.LocalDateTime;


public class EmploymentContractInternalReadOnlyDTO {

    private Long contractId;


    private Long employeeId;

    private String employeeFullName;


    private ContractType contractType;


    private ContractStatus contractStatus;


    private String fileUrl;


    private LocalDate startDate;


    private LocalDate endDate;


    private Long uploadedBy;


    private LocalDateTime uploadDate;

    public EmploymentContractInternalReadOnlyDTO() {
        super();
    }


    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public ContractStatus getContractStatus() {
        return contractStatus;
    }

    public Long getUploadedBy() {
        return uploadedBy;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public Long getContractId() {
        return contractId;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUploadedBy(Long uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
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

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }
}
