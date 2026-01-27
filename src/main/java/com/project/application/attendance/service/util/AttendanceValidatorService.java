package com.project.application.attendance.service.util;


import com.project.core.exception.Invalidation;
import com.project.infrastructure.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class AttendanceValidatorService {
    private final AttendanceRepository attendanceRepository;


    public AttendanceValidatorService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }


    public void validateClockOut(final LocalDateTime clockOut) {
        if (clockOut.isAfter(LocalDateTime.now())) {
            throw new Invalidation("Clock out is in the future.");
        }
    }



    public void validateClockInEmployeeHireDate(final LocalDateTime clockIn,
                                                 final LocalDate hireDate) {
        if (clockIn.toLocalDate().isBefore(hireDate)) {

            throw new Invalidation("Clock in is before hire date.");
        }
        if (clockIn.isAfter(LocalDateTime.now())) {
            throw new Invalidation("Clock in is in the future.");
        }
    }
}
