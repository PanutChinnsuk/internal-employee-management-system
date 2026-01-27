package com.project.api.request.salaryhistory;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class SalaryHistoryIdRequest {
    @NotNull
    @PositiveOrZero
    private Long salaryHistoryId;


    public SalaryHistoryIdRequest() {
        super();
    }

    public void setSalaryHistoryId(Long salaryHistoryId) {
        this.salaryHistoryId = salaryHistoryId;
    }

    public Long getSalaryHistoryId() {
        return salaryHistoryId;
    }


}
