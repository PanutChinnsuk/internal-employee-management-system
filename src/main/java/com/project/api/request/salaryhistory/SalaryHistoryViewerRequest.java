package com.project.api.request.salaryhistory;

import com.project.api.dto.filter.SalaryHistoryFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class SalaryHistoryViewerRequest {
    @Valid
    @NotNull
    private SalaryHistoryFilterDTO salaryHistoryFilterDTO;

    public SalaryHistoryViewerRequest() {
        super();
    }

    public void setSalaryHistoryFilterDTO(SalaryHistoryFilterDTO salaryHistoryFilterDTO) {
        this.salaryHistoryFilterDTO = salaryHistoryFilterDTO;
    }

    public SalaryHistoryFilterDTO getSalaryHistoryFilterDTO() {
        return salaryHistoryFilterDTO;
    }
}
