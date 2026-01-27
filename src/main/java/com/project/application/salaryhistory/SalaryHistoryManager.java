package com.project.application.salaryhistory;


import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.SalaryHistory;
import com.project.infrastructure.repository.SalaryHistoryRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class SalaryHistoryManager {
    private final SalaryHistoryRepository salaryHistoryRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;


    public SalaryHistoryManager(SalaryHistoryRepository salaryHistoryRepository,
                                GlobalLogger globalLogger,
                                EntityMapperService entityMapperService) {
        this.salaryHistoryRepository = salaryHistoryRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;

    }

    public void save(final SalaryHistory salaryHistory) {
        salaryHistoryRepository.save(salaryHistory);
    }


    public SalaryHistoryInternalReadOnlyDTO saveAndGetDTO(final SalaryHistory salaryHistory,
                                                          final String logMessage) {


        SalaryHistoryInternalReadOnlyDTO saved = entityMapperService.globalMapper(
                salaryHistoryRepository.save(salaryHistory),
                SalaryHistoryInternalReadOnlyDTO.class
        );

        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }

        return saved;
    }

    public SalaryHistoryInternalReadOnlyDTO getDTO(final SalaryHistory salaryHistory) {
        return entityMapperService.globalMapper(
                salaryHistory, SalaryHistoryInternalReadOnlyDTO.class
        );
    }

    public <T> Page<T> getDTO(final Page<SalaryHistory> page,
                              final Class<T> dtoClass) {
        return page.map(
                sh -> entityMapperService.globalMapper(
                        sh, dtoClass
                )
        );
    }


}
