package com.project.application.salaryhistory.service.util;


import com.project.core.exception.NotFound;
import com.project.infrastructure.model.SalaryHistory;
import com.project.infrastructure.repository.SalaryHistoryRepository;
import org.springframework.stereotype.Service;

@Service
public class SalaryHistoryFinderService {
    private final SalaryHistoryRepository salaryHistoryRepository;

    public SalaryHistoryFinderService(SalaryHistoryRepository salaryHistoryRepository) {
        this.salaryHistoryRepository = salaryHistoryRepository;
    }

    public SalaryHistory quickGetSalaryHistory(Long salaryHistoryId) {
        return salaryHistoryRepository
                .findById(salaryHistoryId)
                .orElseThrow(() -> new NotFound("Failed to get salary history" +
                        " : Salary history not found by id of " + salaryHistoryId + "."));
    }
}
