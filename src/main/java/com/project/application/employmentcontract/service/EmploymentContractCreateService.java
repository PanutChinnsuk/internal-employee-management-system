package com.project.application.employmentcontract.service;

import com.project.api.dto.employmentcontract.EmploymentContractCreateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;

public interface EmploymentContractCreateService {
    EmploymentContractInternalReadOnlyDTO createEmploymentContract(EmploymentContractCreateDTO employmentContractCreateDTO);
}
