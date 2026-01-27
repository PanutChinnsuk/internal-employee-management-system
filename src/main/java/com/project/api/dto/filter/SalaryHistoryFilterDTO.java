package com.project.api.dto.filter;

import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class SalaryHistoryFilterDTO {
    @PositiveOrZero
    private Long employeeId;

    @PositiveOrZero
    private Long changeBy;

    @PositiveOrZero
    private BigDecimal oldSalaryMin;

    @PositiveOrZero
    private BigDecimal oldSalaryMax;

    @PositiveOrZero
    private BigDecimal newSalaryMin;

    @PositiveOrZero
    private BigDecimal newSalaryMax;

    private LocalDateTime changeDateMin;
    private LocalDateTime changeDateMax;

    public SalaryHistoryFilterDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setChangeBy(Long changeBy) {
        this.changeBy = changeBy;
    }

    public void setChangeDateMax(LocalDateTime changeDateMax) {
        this.changeDateMax = changeDateMax;
    }

    public void setChangeDateMin(LocalDateTime changeDateMin) {
        this.changeDateMin = changeDateMin;
    }

    public void setNewSalaryMax(BigDecimal newSalaryMax) {
        this.newSalaryMax = newSalaryMax;
    }

    public void setNewSalaryMin(BigDecimal newSalaryMin) {
        this.newSalaryMin = newSalaryMin;
    }

    public void setOldSalaryMax(BigDecimal oldSalaryMax) {
        this.oldSalaryMax = oldSalaryMax;
    }

    public void setOldSalaryMin(BigDecimal oldSalaryMin) {
        this.oldSalaryMin = oldSalaryMin;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getChangeBy() {
        return changeBy;
    }

    public BigDecimal getNewSalaryMax() {
        return newSalaryMax;
    }

    public BigDecimal getNewSalaryMin() {
        return newSalaryMin;
    }

    public BigDecimal getOldSalaryMax() {
        return oldSalaryMax;
    }

    public BigDecimal getOldSalaryMin() {
        return oldSalaryMin;
    }

    public LocalDateTime getChangeDateMax() {
        return changeDateMax;
    }

    public LocalDateTime getChangeDateMin() {
        return changeDateMin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SalaryHistoryFilterDTO that = (SalaryHistoryFilterDTO) o;
        return Objects.equals(employeeId, that.employeeId) &&
                Objects.equals(changeBy, that.changeBy) &&
                Objects.equals(oldSalaryMin, that.oldSalaryMin) &&
                Objects.equals(oldSalaryMax, that.oldSalaryMax) &&
                Objects.equals(newSalaryMin, that.newSalaryMin) &&
                Objects.equals(newSalaryMax, that.newSalaryMax) &&
                Objects.equals(changeDateMin, that.changeDateMin) &&
                Objects.equals(changeDateMax, that.changeDateMax);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                employeeId,
                changeBy,
                oldSalaryMin,
                oldSalaryMax,
                newSalaryMin,
                newSalaryMax,
                changeDateMin,
                changeDateMax
        );
    }

}
