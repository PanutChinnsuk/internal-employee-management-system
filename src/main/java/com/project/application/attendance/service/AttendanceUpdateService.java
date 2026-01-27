package com.project.application.attendance.service;

import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;

public interface AttendanceUpdateService {
    AttendanceInternalReadOnlyDTO forcedUpdateAttendance(Long attendanceId, AttendanceForcedUpdateDTO attendanceForcedUpdateDTO);

}
