package com.project.api.request.employmentcontract;

import com.project.api.dto.employmentcontract.EmploymentContractCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateEmploymentContractRequest {
    @Valid
    @NotNull
    private EmploymentContractCreateDTO employmentContractCreateDTO;

    public CreateEmploymentContractRequest() {
        super();
    }

    public void setEmploymentContractCreateDTO(EmploymentContractCreateDTO employmentContractCreateDTO) {
        this.employmentContractCreateDTO = employmentContractCreateDTO;
    }

    public EmploymentContractCreateDTO getEmploymentContractCreateDTO() {
        return employmentContractCreateDTO;
    }
}
