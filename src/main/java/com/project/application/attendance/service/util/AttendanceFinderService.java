package com.project.application.attendance.service.util;

import com.project.core.exception.NotFound;
import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

@Service
public class AttendanceFinderService {

    private final AttendanceRepository attendanceRepository;


    public AttendanceFinderService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public Attendance quickGetAttendance(final Long attendanceId) {
        return attendanceRepository.findById(attendanceId).
                orElseThrow(() -> new NotFound("Failed to get attendance " +
                        " : Attendance not found by id of " + attendanceId + "."));
    }
}
