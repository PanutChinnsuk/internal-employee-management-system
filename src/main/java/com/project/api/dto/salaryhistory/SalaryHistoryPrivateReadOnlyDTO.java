package com.project.api.dto.salaryhistory;


import java.math.BigDecimal;
import java.time.LocalDateTime;


public class SalaryHistoryPrivateReadOnlyDTO {

    private Long salaryId;


    private String employeeFullName;


    private BigDecimal oldSalary;


    private BigDecimal newSalary;


    private LocalDateTime changeDate;


    private String note;

    public SalaryHistoryPrivateReadOnlyDTO() {
        super();
    }


    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    public void setNewSalary(BigDecimal newSalary) {
        this.newSalary = newSalary;
    }

    public void setChangeDate(LocalDateTime changeDate) {
        this.changeDate = changeDate;
    }

    public void setSalaryId(Long salaryId) {
        this.salaryId = salaryId;
    }

    public void setOldSalary(BigDecimal oldSalary) {
        this.oldSalary = oldSalary;
    }

    public void setNote(String note) {
        this.note = note;
    }



    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public BigDecimal getNewSalary() {
        return newSalary;
    }

    public BigDecimal getOldSalary() {
        return oldSalary;
    }

    public String getNote() {
        return note;
    }

    public Long getSalaryId() {
        return salaryId;
    }

    public LocalDateTime getChangeDate() {
        return changeDate;
    }


}
