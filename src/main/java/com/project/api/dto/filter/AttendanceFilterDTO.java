package com.project.api.dto.filter;

import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class AttendanceFilterDTO {
    @PositiveOrZero
    private Long employeeId;

    private LocalDateTime clockInMin;
    private LocalDateTime clockInMax;

    private LocalDateTime clockOutMin;
    private LocalDateTime clockOutMax;

    @PositiveOrZero
    private BigDecimal workHoursMin;

    @PositiveOrZero
    private BigDecimal workHoursMax;

    private LocalDateTime withinMin;
    private LocalDateTime withinMax;

    public AttendanceFilterDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setClockInMax(LocalDateTime clockInMax) {
        this.clockInMax = clockInMax;
    }

    public void setClockInMin(LocalDateTime clockInMin) {
        this.clockInMin = clockInMin;
    }

    public void setClockOutMax(LocalDateTime clockOutMax) {
        this.clockOutMax = clockOutMax;
    }

    public void setClockOutMin(LocalDateTime clockOutMin) {
        this.clockOutMin = clockOutMin;
    }

    public void setWorkHoursMax(BigDecimal workHoursMax) {
        this.workHoursMax = workHoursMax;
    }

    public void setWorkHoursMin(BigDecimal workHoursMin) {
        this.workHoursMin = workHoursMin;
    }

    public void setWithinMax(LocalDateTime withinMax) {
        this.withinMax = withinMax;
    }

    public void setWithinMin(LocalDateTime withinMin) {
        this.withinMin = withinMin;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public BigDecimal getWorkHoursMax() {
        return workHoursMax;
    }

    public BigDecimal getWorkHoursMin() {
        return workHoursMin;
    }

    public LocalDateTime getClockInMax() {
        return clockInMax;
    }

    public LocalDateTime getClockInMin() {
        return clockInMin;
    }

    public LocalDateTime getClockOutMax() {
        return clockOutMax;
    }

    public LocalDateTime getClockOutMin() {
        return clockOutMin;
    }

    public LocalDateTime getWithinMax() {
        return withinMax;
    }

    public LocalDateTime getWithinMin() {
        return withinMin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AttendanceFilterDTO that = (AttendanceFilterDTO) o;
        return Objects.equals(employeeId, that.employeeId) &&
                Objects.equals(clockInMin, that.clockInMin) &&
                Objects.equals(clockInMax, that.clockInMax) &&
                Objects.equals(clockOutMin, that.clockOutMin) &&
                Objects.equals(clockOutMax, that.clockOutMax) &&
                Objects.equals(workHoursMin, that.workHoursMin) &&
                Objects.equals(workHoursMax, that.workHoursMax) &&
                Objects.equals(withinMin, that.withinMin) &&
                Objects.equals(withinMax, that.withinMax);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                employeeId,
                clockInMin,
                clockInMax,
                clockOutMin,
                clockOutMax,
                workHoursMin,
                workHoursMax,
                withinMin,
                withinMax
        );
    }

}
