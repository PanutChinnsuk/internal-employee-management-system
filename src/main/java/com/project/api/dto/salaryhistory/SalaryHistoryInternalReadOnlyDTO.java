package com.project.api.dto.salaryhistory;


import java.math.BigDecimal;
import java.time.LocalDateTime;


public class SalaryHistoryInternalReadOnlyDTO {

    private Long salaryId;


    private Long employeeId;

    private String employeeFullName;

    private BigDecimal oldSalary;


    private BigDecimal newSalary;


    private Long changeBy;


    private LocalDateTime changeDate;


    private String note;

    public SalaryHistoryInternalReadOnlyDTO() {
        super();
    }


    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public String getNote() {
        return note;
    }

    public BigDecimal getNewSalary() {
        return newSalary;
    }

    public BigDecimal getOldSalary() {
        return oldSalary;
    }

    public Long getChangeBy() {
        return changeBy;
    }

    public LocalDateTime getChangeDate() {
        return changeDate;
    }

    public Long getSalaryId() {
        return salaryId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setNewSalary(BigDecimal newSalary) {
        this.newSalary = newSalary;
    }

    public void setOldSalary(BigDecimal oldSalary) {
        this.oldSalary = oldSalary;
    }

    public void setChangeBy(Long changeBy) {
        this.changeBy = changeBy;
    }

    public void setSalaryId(Long salaryId) {
        this.salaryId = salaryId;
    }

    public void setChangeDate(LocalDateTime changeDate) {
        this.changeDate = changeDate;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }
}
