package com.project.api.request.employmentcontract;

import com.project.api.dto.filter.EmploymentContractFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class EmploymentContractViewerRequest {
    @Valid
    @NotNull
    private EmploymentContractFilterDTO employmentContractFilterDTO;

    public EmploymentContractViewerRequest() {
        super();
    }

    public void setEmploymentContractFilterDTO(EmploymentContractFilterDTO employmentContractFilterDTO) {
        this.employmentContractFilterDTO = employmentContractFilterDTO;
    }

    public EmploymentContractFilterDTO getEmploymentContractFilterDTO() {
        return employmentContractFilterDTO;
    }
}
