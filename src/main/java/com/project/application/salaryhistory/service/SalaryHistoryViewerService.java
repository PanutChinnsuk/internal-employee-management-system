package com.project.application.salaryhistory.service;

import com.project.api.dto.filter.SalaryHistoryFilterDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SalaryHistoryViewerService {
    Page<SalaryHistoryInternalReadOnlyDTO> viewAllSalaryHistory(Pageable pageable);

    SalaryHistoryInternalReadOnlyDTO viewSalaryHistoryBySalaryHistoryId(Long salaryHistoryId);

    Page<SalaryHistoryInternalReadOnlyDTO> salaryHistoryViewer(Pageable pageable,
                                                               SalaryHistoryFilterDTO filter);

    Page<SalaryHistoryPrivateReadOnlyDTO> viewAllCurrentLoggedSalaryHistory(
            Pageable pageable, Long currentEmployeeId
    );
}
