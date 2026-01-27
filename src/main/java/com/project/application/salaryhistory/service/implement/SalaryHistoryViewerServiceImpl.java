package com.project.application.salaryhistory.service.implement;


import com.project.application.salaryhistory.SalaryHistoryManager;
import com.project.application.salaryhistory.service.SalaryHistoryViewerService;
import com.project.application.salaryhistory.service.util.SalaryHistoryFinderService;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.dto.filter.SalaryHistoryFilterDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.SalaryHistory;
import com.project.infrastructure.repository.SalaryHistoryRepository;
import com.project.infrastructure.specification.SalaryHistorySpecification;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class SalaryHistoryViewerServiceImpl implements SalaryHistoryViewerService {
    private final GlobalLogger globalLogger;
    private final SalaryHistoryRepository salaryHistoryRepository;
    private final SalaryHistorySpecification salaryHistorySpecification;
    private final SalaryHistoryFinderService salaryHistoryFinderService;
    private final SalaryHistoryManager salaryHistoryManager;


    public SalaryHistoryViewerServiceImpl(GlobalLogger globalLogger,
                                          SalaryHistoryRepository salaryHistoryRepository,
                                          SalaryHistorySpecification salaryHistorySpecification,
                                          SalaryHistoryFinderService salaryHistoryFinderService,
                                          SalaryHistoryManager salaryHistoryManager) {
        this.globalLogger = globalLogger;
        this.salaryHistoryRepository = salaryHistoryRepository;
        this.salaryHistorySpecification = salaryHistorySpecification;
        this.salaryHistoryFinderService = salaryHistoryFinderService;
        this.salaryHistoryManager = salaryHistoryManager;

    }




    private <T> Page<T> specificationViewer(final Pageable pageable,
                                                                       final Specification<SalaryHistory> specification,
                                            final Class<T> dtoClass) {
        Page<SalaryHistory> result = specification == null
                ? salaryHistoryRepository.findAll(pageable)
                : salaryHistoryRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<T> found = salaryHistoryManager
                .getDTO(result, dtoClass);

        globalLogger.globalLogSetPage(found);
        return found;
    }

    @Override
    public Page<SalaryHistoryInternalReadOnlyDTO> viewAllSalaryHistory(final Pageable pageable) {
        return specificationViewer(pageable, null,
                SalaryHistoryInternalReadOnlyDTO.class);
    }

    @Override
    @Cacheable(value = "salaryHistory", key = "#salaryHistoryId",
            sync = true)
    public SalaryHistoryInternalReadOnlyDTO viewSalaryHistoryBySalaryHistoryId(final Long salaryHistoryId) {
        SalaryHistory salaryHistory = salaryHistoryFinderService
                .quickGetSalaryHistory(salaryHistoryId);

        SalaryHistoryInternalReadOnlyDTO dto = salaryHistoryManager
                .getDTO(salaryHistory);



        globalLogger.globalLog("Get salary history by id: " + salaryHistoryId + ".",
                null, false);
        return dto;
    }


    @Override
    public Page<SalaryHistoryInternalReadOnlyDTO> salaryHistoryViewer(final Pageable pageable,
                                                                      final SalaryHistoryFilterDTO filter) {

        Long employeeId = filter.getEmployeeId();
        Long changeBy = filter.getChangeBy();
        BigDecimal oldSalaryMin = filter.getOldSalaryMin();
        BigDecimal oldSalaryMax = filter.getOldSalaryMax();
        BigDecimal newSalaryMin = filter.getNewSalaryMin();
        BigDecimal newSalaryMax = filter.getNewSalaryMax();
        LocalDateTime changeDateMin = filter.getChangeDateMin();
        LocalDateTime changeDateMax = filter.getChangeDateMax();


        if (GenericHelper.isNotNull(oldSalaryMin, oldSalaryMax)) {
            RangeValidation.minNotGreaterThanMaxBigDecimal(oldSalaryMin, oldSalaryMax);
        }

        if (GenericHelper.isNotNull(newSalaryMin, newSalaryMax)) {
            RangeValidation.minNotGreaterThanMaxBigDecimal(newSalaryMin, newSalaryMax);
        }

        if (GenericHelper.isNotNull(changeDateMin, changeDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(changeDateMin, changeDateMax);
        }

        Specification<SalaryHistory> specification =
                salaryHistorySpecification.findByEmployeeId(employeeId)
                        .and(salaryHistorySpecification.findByChangeByEmployeeId(changeBy))
                        .and(salaryHistorySpecification.findByOldSalaryRange(
                                oldSalaryMin,
                                oldSalaryMax
                        ))
                        .and(salaryHistorySpecification.findByNewSalaryRange(
                                newSalaryMin,
                                newSalaryMax
                        ))
                        .and(salaryHistorySpecification.findByChangeDateRange(
                                changeDateMin,
                                changeDateMax
                        ));


        return specificationViewer(pageable, specification,
                SalaryHistoryInternalReadOnlyDTO.class);
    }

    @Override
    @Cacheable(value = "allCurrentLoggedsSalaryHistory",
            key = "#currentEmployeeId",
            sync = true)
    public Page<SalaryHistoryPrivateReadOnlyDTO> viewAllCurrentLoggedSalaryHistory(final Pageable pageable,
                                                                                   final Long currentEmployeeId) {
        globalLogger.globalLog("Get all logged salary history.",
                null, false);
        return specificationViewer(pageable,
                salaryHistorySpecification.findByEmployeeId(
                        currentEmployeeId),
                SalaryHistoryPrivateReadOnlyDTO.class);
    }
}
