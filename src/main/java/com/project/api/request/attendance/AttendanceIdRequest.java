package com.project.api.request.attendance;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class AttendanceIdRequest {
    @NotNull
    @PositiveOrZero
    private Long attendanceId;

    public AttendanceIdRequest() {
        super();
    }

    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }

    public Long getAttendanceId() {
        return attendanceId;
    }
}
