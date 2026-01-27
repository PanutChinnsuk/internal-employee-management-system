package com.project.api.dto.attendance;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class AttendanceInternalReadOnlyDTO {

    private Long attendanceId;

    private Long employeeId;

    private String employeeFullName;


    private LocalDateTime clockIn;


    private LocalDateTime clockOut;


    private BigDecimal workHours;


    private String note;



    public AttendanceInternalReadOnlyDTO() {
        super();
    }



    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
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

    public Long getAttendanceId() {
        return attendanceId;
    }

    public String getNote() {
        return note;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setWorkHours(BigDecimal workHours) {
        this.workHours = workHours;
    }

    public void setClockOut(LocalDateTime clockOut) {
        this.clockOut = clockOut;
    }

    public void setClockIn(LocalDateTime clockIn) {
        this.clockIn = clockIn;
    }

    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }
}
