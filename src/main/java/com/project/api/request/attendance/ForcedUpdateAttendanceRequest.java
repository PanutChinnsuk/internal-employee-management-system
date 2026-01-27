package com.project.api.request.attendance;

import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class ForcedUpdateAttendanceRequest {
    @NotNull
    @PositiveOrZero
    private Long attendanceId;


    @Valid
    @NotNull
    private AttendanceForcedUpdateDTO attendanceForcedUpdateDTO;

    public  ForcedUpdateAttendanceRequest() {
        super();
    }

    public void setAttendanceId(Long attendanceId) {
        this.attendanceId = attendanceId;
    }

    public void setAttendanceForcedUpdateDTO(AttendanceForcedUpdateDTO attendanceForcedUpdateDTO) {
        this.attendanceForcedUpdateDTO = attendanceForcedUpdateDTO;
    }

    public Long getAttendanceId() {
        return attendanceId;
    }

    public AttendanceForcedUpdateDTO getAttendanceForcedUpdateDTO() {
        return attendanceForcedUpdateDTO;
    }
}
