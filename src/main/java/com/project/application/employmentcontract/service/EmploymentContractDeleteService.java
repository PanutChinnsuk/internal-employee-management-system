package com.project.application.employmentcontract.service;

import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;

public interface EmploymentContractDeleteService {

    EmploymentContractInternalReadOnlyDTO intentionalDeleteEmploymentContract(Long employmentContractId);

}
