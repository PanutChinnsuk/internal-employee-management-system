package com.project.api.dto.attendance;




import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class AttendanceForcedUpdateDTO {




    @PositiveOrZero
    private Long employeeId;


    private LocalDateTime clockIn;


    private LocalDateTime clockOut;


    @PositiveOrZero
    private BigDecimal workHours;

    @NotBlankIfPresent
    private String note;



    public AttendanceForcedUpdateDTO() {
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
