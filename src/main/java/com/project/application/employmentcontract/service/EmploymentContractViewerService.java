package com.project.application.employmentcontract.service;

import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import com.project.api.dto.filter.EmploymentContractFilterDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmploymentContractViewerService {
    Page<EmploymentContractInternalReadOnlyDTO> employmentContractViewer(
            Pageable pageable,
            EmploymentContractFilterDTO filter
    );

    Page<EmploymentContractInternalReadOnlyDTO> viewAllEmploymentContract(
            Pageable pageable
    );

    EmploymentContractInternalReadOnlyDTO viewEmploymentContractById(
            Long employmentContractId
    );

    Page<EmploymentContractPrivateReadOnlyDTO> viewAllCurrentLoggedEmploymentContract(
            Pageable pageable, Long currentEmployeeId
    );


}
