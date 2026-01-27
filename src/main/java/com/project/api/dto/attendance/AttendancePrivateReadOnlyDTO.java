package com.project.api.dto.attendance;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class AttendancePrivateReadOnlyDTO {

    private Long attendanceId;


    private String employeeFullName;


    private LocalDateTime clockIn;


    private LocalDateTime clockOut;


    private BigDecimal workHours;


    private String note;



    public AttendancePrivateReadOnlyDTO() {
        super();
    }


    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }

    public void setClockIn(LocalDateTime clockIn) {
        this.clockIn = clockIn;
    }

    public void setClockOut(LocalDateTime clockOut) {
        this.clockOut = clockOut;
    }

    public void setWorkHours(BigDecimal workHours) {
        this.workHours = workHours;
    }

    public Long getAttendanceId() {
        return attendanceId;
    }

    public String getNote() {
        return note;
    }

    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public BigDecimal getWorkHours() {
        return workHours;
    }

    public LocalDateTime getClockOut() {
        return clockOut;
    }

    public LocalDateTime getClockIn() {
        return clockIn;
    }
}
