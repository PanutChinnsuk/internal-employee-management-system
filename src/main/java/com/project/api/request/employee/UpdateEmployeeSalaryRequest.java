package com.project.api.request.employee;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public class UpdateEmployeeSalaryRequest {
    @NotNull
    @PositiveOrZero
    private Long employeeId;

    @NotNull
    @PositiveOrZero
    private BigDecimal newSalary;

    @NotBlankIfPresent
    private String optionalNote;

    public UpdateEmployeeSalaryRequest() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setNewSalary(BigDecimal newSalary) {
        this.newSalary = newSalary;
    }

    public void setOptionalNote(String optionalNote) {
        this.optionalNote = optionalNote;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public BigDecimal getNewSalary() {
        return newSalary;
    }

    public String getOptionalNote() {
        return optionalNote;
    }
}
