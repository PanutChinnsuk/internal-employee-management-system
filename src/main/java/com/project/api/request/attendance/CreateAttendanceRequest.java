package com.project.api.request.attendance;

import com.project.api.dto.attendance.AttendanceCreateDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class CreateAttendanceRequest {

    @Valid
    @NotNull
    private AttendanceCreateDTO attendanceCreateDTO;

    public CreateAttendanceRequest() {
        super();
    }

    public void setAttendanceCreateDTO(AttendanceCreateDTO attendanceCreateDTO) {
        this.attendanceCreateDTO = attendanceCreateDTO;
    }

    public AttendanceCreateDTO getAttendanceCreateDTO() {
        return attendanceCreateDTO;
    }


}
