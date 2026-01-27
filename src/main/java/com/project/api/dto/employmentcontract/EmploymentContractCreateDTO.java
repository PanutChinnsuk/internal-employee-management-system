package com.project.api.dto.employmentcontract;

import com.project.core.enumlist.ContractType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;


public class EmploymentContractCreateDTO {



    @NotNull
    @PositiveOrZero
    private Long employeeId;


    @NotNull
    private ContractType contractType;


    @NotBlank
    private String fileUrl;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;





    public EmploymentContractCreateDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setContractType(ContractType contractType) {
        this.contractType = contractType;
    }



    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }





    public Long getEmployeeId() {
        return employeeId;
    }

    public ContractType getContractType() {
        return contractType;
    }



    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }





    public String getFileUrl() {
        return fileUrl;
    }


}
