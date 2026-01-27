package com.project.application.attendance.service;

import com.project.api.dto.attendance.AttendanceCreateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;

public interface AttendanceCreateService {
    AttendanceInternalReadOnlyDTO createAttendance(AttendanceCreateDTO attendanceCreateDTO);

}
