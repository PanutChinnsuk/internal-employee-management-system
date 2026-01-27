package com.project.api.request.employmentcontract;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public class ReactivateEmploymentContractRequest {
    @NotNull
    @PositiveOrZero
    private Long employmentContractId;

    @NotNull
    private LocalDate newStartDate;

    @NotNull
    private LocalDate newEndDate;

    public ReactivateEmploymentContractRequest() {
        super();
    }

    public void setEmploymentContractId(Long employmentContractId) {
        this.employmentContractId = employmentContractId;
    }

    public void setNewEndDate(LocalDate newEndDate) {
        this.newEndDate = newEndDate;
    }

    public void setNewStartDate(LocalDate newStartDate) {
        this.newStartDate = newStartDate;
    }

    public Long getEmploymentContractId() {
        return employmentContractId;
    }

    public LocalDate getNewEndDate() {
        return newEndDate;
    }

    public LocalDate getNewStartDate() {
        return newStartDate;
    }
}
