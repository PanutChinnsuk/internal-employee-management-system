package com.project.api.dto.attendance;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class AttendanceCreateDTO {


    @NotNull
    @PositiveOrZero
    private Long employeeId;


    @NotNull
    private LocalDateTime clockIn;

    @NotNull
    private LocalDateTime clockOut;

    @NotNull
    @PositiveOrZero
    private BigDecimal workHours;


    private String note;



    public AttendanceCreateDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }



    public void setClockIn(LocalDateTime clockIn) {
        this.clockIn = clockIn;
    }

    public void setClockOut(LocalDateTime clockOut) {
        this.clockOut = clockOut;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setWorkHours(BigDecimal workHours) {
        this.workHours = workHours;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public BigDecimal getWorkHours() {
        return workHours;
    }

    public LocalDateTime getClockIn() {
        return clockIn;
    }

    public LocalDateTime getClockOut() {
        return clockOut;
    }



    public String getNote() {
        return note;
    }


}
