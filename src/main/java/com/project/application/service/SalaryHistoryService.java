package com.project.application.service;

import com.project.application.salaryhistory.service.SalaryHistoryViewerService;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import com.project.api.request.salaryhistory.SalaryHistoryIdRequest;
import com.project.api.request.salaryhistory.SalaryHistoryViewerRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class SalaryHistoryService {
    private final SalaryHistoryViewerService salaryHistoryViewerService;
    private final CurrentUserService currentUserService;

    public SalaryHistoryService(SalaryHistoryViewerService salaryHistoryViewerService,
                                CurrentUserService currentUserService) {
        this.salaryHistoryViewerService = salaryHistoryViewerService;
        this.currentUserService = currentUserService;
    }





    @Transactional(readOnly = true)
    @Cacheable(value = "allSalaryHistory",
            key = "#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<SalaryHistoryInternalReadOnlyDTO> viewAllSalaryHistory(final Pageable pageable) {
        return salaryHistoryViewerService.viewAllSalaryHistory(pageable);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "salaryHistoryList",
            key = "#salaryHistoryViewerRequest.salaryHistoryFilterDTO +" +
                    " '-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize +" +
                    " '-' + #pageable.sort.toString() : 'UNPAGED')",
            sync = true)
    public Page<SalaryHistoryInternalReadOnlyDTO> salaryHistoryViewer(final Pageable pageable,
                                                                      final SalaryHistoryViewerRequest salaryHistoryViewerRequest) {
        return salaryHistoryViewerService.salaryHistoryViewer(pageable,
                salaryHistoryViewerRequest.getSalaryHistoryFilterDTO());
    }



    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<SalaryHistoryInternalReadOnlyDTO> viewSalaryHistoryBySalaryHistoryId(final List<SalaryHistoryIdRequest>
                                                                                         salaryHistoryIdRequests) {
        Function<SalaryHistoryIdRequest, SalaryHistoryInternalReadOnlyDTO> f = r ->
                salaryHistoryViewerService.viewSalaryHistoryBySalaryHistoryId(r.getSalaryHistoryId());

        return StreamMapper.map(salaryHistoryIdRequests, f);
    }

    @Transactional(readOnly = true)
    public Page<SalaryHistoryPrivateReadOnlyDTO> viewAllCurrentLoggedSalaryHistory(final Pageable pageable) {
        return salaryHistoryViewerService.viewAllCurrentLoggedSalaryHistory(pageable,
                currentUserService.getCurrentLoggedEmployeeId());
    }
}
