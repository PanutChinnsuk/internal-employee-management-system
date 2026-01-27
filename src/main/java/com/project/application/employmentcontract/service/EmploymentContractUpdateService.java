package com.project.application.employmentcontract.service;

import com.project.api.dto.employmentcontract.EmploymentContractForcedUpdateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;

public interface EmploymentContractUpdateService {
    EmploymentContractInternalReadOnlyDTO forcedUpdateEmploymentContract(
            Long employmentContractId,
            EmploymentContractForcedUpdateDTO employmentContractForcedUpdateDTO
    );
}
