package com.project.api.request.employmentcontract;

import com.project.api.dto.employmentcontract.EmploymentContractForcedUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class ForcedUpdateEmploymentContractRequest {
    @NotNull
    @PositiveOrZero
    private Long employmentContractId;

    @Valid
    @NotNull
    private EmploymentContractForcedUpdateDTO employmentContractForcedUpdateDTO;

    public ForcedUpdateEmploymentContractRequest() {
        super();
    }

    public void setEmploymentContractId(Long employmentContractId) {
        this.employmentContractId = employmentContractId;
    }

    public void setEmploymentContractForcedUpdateDTO(EmploymentContractForcedUpdateDTO employmentContractForcedUpdateDTO) {
        this.employmentContractForcedUpdateDTO = employmentContractForcedUpdateDTO;
    }

    public Long getEmploymentContractId() {
        return employmentContractId;
    }

    public EmploymentContractForcedUpdateDTO getEmploymentContractForcedUpdateDTO() {
        return employmentContractForcedUpdateDTO;
    }
}
