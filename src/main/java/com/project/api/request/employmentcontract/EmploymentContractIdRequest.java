package com.project.api.request.employmentcontract;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class EmploymentContractIdRequest {
    @NotNull
    @PositiveOrZero
    private Long employmentContractId;

    public EmploymentContractIdRequest() {
        super();
    }

    public void setEmploymentContractId(Long employmentContractId) {
        this.employmentContractId = employmentContractId;
    }

    public Long getEmploymentContractId() {
        return employmentContractId;
    }
}
