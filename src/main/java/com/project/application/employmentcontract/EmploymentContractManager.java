package com.project.application.employmentcontract;

import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.EmploymentContract;
import com.project.infrastructure.repository.EmploymentContractRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.function.Consumer;

@Service
public class EmploymentContractManager {
    private final GlobalLogger globalLogger;
    private final EmploymentContractRepository employmentContractRepository;
    private final EntityMapperService entityMapperService;

    public EmploymentContractManager(GlobalLogger globalLogger,
                                     EmploymentContractRepository employmentContractRepository,
                                     EntityMapperService entityMapperService) {
        this.globalLogger = globalLogger;
        this.employmentContractRepository = employmentContractRepository;
        this.entityMapperService = entityMapperService;


    }



    public EmploymentContractInternalReadOnlyDTO saveAndGetDTO(final EmploymentContract employmentContract,
                                                               final String logMessage) {
        EmploymentContractInternalReadOnlyDTO saved = entityMapperService
                .globalMapper(employmentContractRepository.save(employmentContract),
                        EmploymentContractInternalReadOnlyDTO.class);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }

    public void deleteAndLog(final EmploymentContract employmentContract,
                             final String logMessage,
                             final EmploymentContractInternalReadOnlyDTO optionalDTO) {
        employmentContractRepository.delete(employmentContract);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, optionalDTO, false);
        }

    }

    public EmploymentContractInternalReadOnlyDTO getDTO(final EmploymentContract employmentContract) {
        return entityMapperService.globalMapper(
                employmentContract, EmploymentContractInternalReadOnlyDTO.class
        );
    }

    public <T> Page<T> getDTO(final Page<EmploymentContract> page,
                              final Class<T> dtoClass) {
        return page.map(
                ec -> entityMapperService.globalMapper(
                        ec, dtoClass
                )
        );
    }


    public ContractStatus getContractStatusAccordingly(final LocalDate startDate,
                                              final LocalDate endDate) {
        LocalDate now = LocalDate.now();

        boolean isPending = now.isBefore(startDate);
        boolean isActive = (now.isAfter(startDate) || now.isEqual(startDate)) &&
                now.isBefore(endDate);

        boolean isExpired = now.isAfter(endDate) || now.isEqual(endDate);

        ContractStatus returnStatus = ContractStatus.SUSPENDED;

        if (isPending) {
            returnStatus = ContractStatus.PENDING;
        }else if (isActive) {
            returnStatus = ContractStatus.ACTIVE;
        }else if (isExpired) {
            returnStatus = ContractStatus.EXPIRED;
        }

        return returnStatus;
    }

    public EmploymentContractInternalReadOnlyDTO executeEmploymentContractUpdate(final EmploymentContract employmentContract,
                                                                                 final String logMessage,
                                                                                 final List<Consumer<EmploymentContract>> updateField) {
        updateField.forEach(c -> c.accept(employmentContract));

        return saveAndGetDTO(employmentContract, logMessage);
    }







}
