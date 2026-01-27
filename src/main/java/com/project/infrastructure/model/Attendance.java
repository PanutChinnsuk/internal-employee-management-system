package com.project.infrastructure.model;

import com.project.core.exception.Invalidation;
import com.project.core.ModelValidator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@DynamicUpdate
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_id")
    private Long attendanceId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @NotNull
    @Column(name = "clock_in", nullable = false)
    private LocalDateTime clockIn;

    @NotNull
    @Column(name = "clock_out", nullable = false)
    private LocalDateTime clockOut;

    @NotNull
    @Column(name = "work_hours", nullable = false)
    private BigDecimal workHours;

    @Column(name = "note")
    private String note;






    private void validateClockInClockOut(LocalDateTime clockIn, LocalDateTime clockOut) {
        if (clockIn.isAfter(clockOut)) {
            throw new Invalidation("clock in is after clock out.");
        }
        if (clockIn.isAfter(LocalDateTime.now())) {
            throw new Invalidation("clock in is in the future.");
        }
    }





    protected Attendance() {

    }

    public Attendance(Employee employee,
                      LocalDateTime clockIn,
                      LocalDateTime clockOut,
                      BigDecimal workHours,
                      String note) {

        ModelValidator.validateEmployeeFields(employee);
        validateClockInClockOut(clockIn, clockOut);

        this.employee = employee;
        this.clockIn = clockIn;
        this.clockOut = clockOut;
        this.workHours = workHours;
        this.note = note;
    }



    public void changeEmployee(Employee employee) {
        ModelValidator.validateEmployeeFields(employee);
        this.employee = employee;
    }

    public void changeClockIn(LocalDateTime clockIn) {
        validateClockInClockOut(clockIn, this.clockOut);
        this.clockIn = clockIn;
    }

    public void changeClockOut(LocalDateTime clockOut) {
        validateClockInClockOut(this.clockIn, clockOut);
        this.clockOut = clockOut;
    }

    public void changeClockInClockOut(LocalDateTime clockIn,LocalDateTime clockOut) {
        validateClockInClockOut(clockIn, clockOut);
        this.clockIn = clockIn;
        this.clockOut = clockOut;
    }

    public void changeWorkHours(BigDecimal workHours) {
        this.workHours = workHours;
    }

    //Can back to null
    public void changeNote(String note) {
        this.note = note;
    }


    public Employee getEmployee() {
        return employee;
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


}
