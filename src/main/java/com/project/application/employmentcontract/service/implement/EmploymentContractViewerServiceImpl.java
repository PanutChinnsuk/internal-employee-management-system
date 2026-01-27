package com.project.application.employmentcontract.service.implement;

import com.project.application.employmentcontract.EmploymentContractManager;
import com.project.application.employmentcontract.service.EmploymentContractViewerService;
import com.project.application.employmentcontract.service.util.EmploymentContractFinderService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import com.project.api.dto.filter.EmploymentContractFilterDTO;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.EmploymentContract;
import com.project.infrastructure.repository.EmploymentContractRepository;
import com.project.infrastructure.specification.EmploymentContractSpecification;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class EmploymentContractViewerServiceImpl implements EmploymentContractViewerService {
    private final GlobalLogger globalLogger;
    private final EmploymentContractRepository employmentContractRepository;
    private final EmploymentContractSpecification employmentContractSpecification;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmploymentContractFinderService employmentContractFinderService;
    private final EmploymentContractManager employmentContractManager;


    public EmploymentContractViewerServiceImpl(GlobalLogger globalLogger,
                                               EmploymentContractRepository employmentContractRepository,
                                               EmploymentContractSpecification employmentContractSpecification,
                                               EmploymentContractValidatorService employmentContractValidatorService,
                                               EmploymentContractFinderService employmentContractFinderService,
                                               EmploymentContractManager employmentContractManager) {
        this.globalLogger = globalLogger;
        this.employmentContractRepository = employmentContractRepository;
        this.employmentContractSpecification = employmentContractSpecification;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employmentContractFinderService = employmentContractFinderService;
        this.employmentContractManager = employmentContractManager;


    }








    private <T> Page<T> specificationViewer(final Pageable pageable,
                                                                            final Specification<EmploymentContract> specification,
                                            Class<T> dtoClass) {

        Page<EmploymentContract> result = specification == null
                ? employmentContractRepository.findAll(pageable)
                : employmentContractRepository.findAll(specification, pageable);


        CollectionHelper.validatePage(result);

        Page<T> found = employmentContractManager.getDTO(result,
                dtoClass);

        globalLogger.globalLogSetPage(found);
        return found;
    }


    @Override
    public Page<EmploymentContractInternalReadOnlyDTO> employmentContractViewer(final Pageable pageable,
                                                                                final EmploymentContractFilterDTO filter) {
        Long employeeId = filter.getEmployeeId();
        ContractType contractType = filter.getContractType();
        ContractStatus contractStatus = filter.getContractStatus();
        LocalDate startDateMin = filter.getStartDateMin();
        LocalDate startDateMax = filter.getStartDateMax();
        LocalDate endDateMin = filter.getEndDateMin();
        LocalDate endDateMax = filter.getEndDateMax();
        Long uploadedBy = filter.getUploadedBy();
        LocalDateTime uploadDateMin = filter.getUploadDateMin();
        LocalDateTime uploadDateMax = filter.getUploadDateMax();
        Integer expireWithin = filter.getExpireWithin();
        LocalDate expiredAt = filter.getExpiredAt();



        if (GenericHelper.isNotNull(startDateMin, startDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(startDateMin, startDateMax);
        }

        if (GenericHelper.isNotNull(endDateMin, endDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(endDateMin, endDateMax);
        }


        if (GenericHelper.isNotNull(uploadDateMin, uploadDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(uploadDateMin, uploadDateMax);
        }


        if (GenericHelper.isNotNull(expireWithin, expiredAt)) {
            RangeValidation.startDateNotAfterMaxDate(expiredAt.minus(expireWithin, ChronoUnit.DAYS),
                    expiredAt);
        }

        Specification<EmploymentContract> specification =
                employmentContractSpecification.findByEmployeeId(employeeId)
                        .and(employmentContractSpecification.findByContractType(contractType))
                        .and(employmentContractSpecification.findByContractStatus(contractStatus))
                        .and(employmentContractSpecification.findByStartDateRange(
                                startDateMin,
                                startDateMax
                        ))
                        .and(employmentContractSpecification.findByEndDateRange(
                                endDateMin,
                                endDateMax
                        ))
                        .and(employmentContractSpecification.findUploadByByEmployeeId(uploadedBy))
                        .and(employmentContractSpecification.findByUploadDateRange(
                                uploadDateMin,
                                uploadDateMax
                        ))
                        .and(employmentContractSpecification.findExpiring(expireWithin, expiredAt));


        return specificationViewer(pageable, specification, EmploymentContractInternalReadOnlyDTO.class);
    }

    @Override
    public Page<EmploymentContractInternalReadOnlyDTO> viewAllEmploymentContract(final Pageable pageable) {
        return specificationViewer(pageable, null,
                EmploymentContractInternalReadOnlyDTO.class);
    }

    @Override
    @Cacheable(value = "employmentContracts", key = "#employmentContractId",
            sync = true)
    public EmploymentContractInternalReadOnlyDTO viewEmploymentContractById(final Long employmentContractId) {
        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);


        EmploymentContractInternalReadOnlyDTO dto = employmentContractManager.getDTO(
                employmentContract);


        globalLogger.globalLog("Get employment contract by id: " + employmentContract.getContractId() + ".",
                null, false);
        return dto;
    }

    @Override
    @Cacheable(value = "allCurrentLoggedsEmploymentContracts",
            key = "#currentEmployeeId",
            sync = true)
    public Page<EmploymentContractPrivateReadOnlyDTO> viewAllCurrentLoggedEmploymentContract(final Pageable pageable,
                                                                                             final Long currentEmployeeId) {
        globalLogger.globalLog("Get all logged employment contracts.",
                null, false);
        return specificationViewer(pageable,
                employmentContractSpecification
                        .findByEmployeeId(currentEmployeeId),
                EmploymentContractPrivateReadOnlyDTO.class);
    }




}
