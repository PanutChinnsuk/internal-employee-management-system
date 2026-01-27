package com.project.application.employmentcontract.service;

import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;

import java.time.LocalDate;

public interface EmploymentContractStatusService {
    EmploymentContractInternalReadOnlyDTO terminateEmploymentContract(Long employmentContractId);

    EmploymentContractInternalReadOnlyDTO intentionalUnterminateEmploymentContract(Long employmentContractId);

    EmploymentContractInternalReadOnlyDTO reactivateEmploymentContract(Long employmentContractId,
                                                                       LocalDate newStartDate,
                                                                       LocalDate newEndDate);

    EmploymentContractInternalReadOnlyDTO suspendEmploymentContract(Long employmentContractId);

    EmploymentContractInternalReadOnlyDTO unsuspendEmploymentContract(Long employmentContractId);
}
