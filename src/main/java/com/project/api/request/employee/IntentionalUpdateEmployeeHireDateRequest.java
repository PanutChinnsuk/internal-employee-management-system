package com.project.api.request.employee;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public class IntentionalUpdateEmployeeHireDateRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    private LocalDate newHireDate;

    public IntentionalUpdateEmployeeHireDateRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setNewHireDate(LocalDate newHireDate) {
        this.newHireDate = newHireDate;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public LocalDate getNewHireDate() {
        return newHireDate;
    }
}
