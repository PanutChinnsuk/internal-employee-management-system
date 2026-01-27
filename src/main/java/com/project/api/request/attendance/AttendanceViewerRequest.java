package com.project.api.request.attendance;

import com.project.api.dto.filter.AttendanceFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class AttendanceViewerRequest {

    @Valid
    @NotNull
    private AttendanceFilterDTO attendanceFilterDTO;

    public AttendanceViewerRequest() {
        super();
    }

    public void setAttendanceFilterDTO(AttendanceFilterDTO attendanceFilterDTO) {
        this.attendanceFilterDTO = attendanceFilterDTO;
    }

    public AttendanceFilterDTO getAttendanceFilterDTO() {
        return attendanceFilterDTO;
    }
}
