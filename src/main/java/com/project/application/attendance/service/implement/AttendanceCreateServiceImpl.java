package com.project.application.attendance.service.implement;

import com.project.application.attendance.AttendanceManager;
import com.project.application.attendance.service.AttendanceCreateService;
import com.project.application.attendance.service.util.AttendanceAuditService;
import com.project.application.attendance.service.util.AttendanceValidatorService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.api.dto.attendance.AttendanceCreateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.model.Employee;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AttendanceCreateServiceImpl implements AttendanceCreateService {
    private final EmployeeFinderService employeeFinderService;
    private final AttendanceValidatorService attendanceValidatorService;
    private final AttendanceManager attendanceManager;
    private final AttendanceAuditService attendanceAuditService;


    public AttendanceCreateServiceImpl(EmployeeFinderService employeeFinderService,
                                       AttendanceValidatorService attendanceValidatorService,
                                       AttendanceManager attendanceManager,
                                       AttendanceAuditService attendanceAuditService) {
        this.employeeFinderService = employeeFinderService;
        this.attendanceValidatorService = attendanceValidatorService;
        this.attendanceManager = attendanceManager;
        this.attendanceAuditService = attendanceAuditService;
    }



    @Override
    public AttendanceInternalReadOnlyDTO createAttendance(final AttendanceCreateDTO attendanceCreateDTO) {
        Long employeeId = attendanceCreateDTO.getEmployeeId();
        LocalDateTime clockIn = attendanceCreateDTO.getClockIn();
        LocalDateTime clockOut = attendanceCreateDTO.getClockOut();
        BigDecimal workHours = attendanceCreateDTO.getWorkHours();
        String note = attendanceCreateDTO.getNote();

        Employee employee = employeeFinderService.getActiveEmployee(employeeId);

        RangeValidation.startDateNotAfterMaxDate(clockIn,
                clockOut);

        attendanceValidatorService.validateClockInEmployeeHireDate(clockIn,
                employee.getHireDate());
        attendanceValidatorService.validateClockOut(clockOut);


        Attendance attendance = new Attendance(
                employee,
                clockIn,
                clockOut,
                workHours,
                note
        );

        AttendanceInternalReadOnlyDTO saved = attendanceManager.saveAndGetDTO(attendance,
                "Created attendance of employee id " +
                        employeeId + ".");

        attendanceAuditService.logCreate(saved.getAttendanceId());
        return saved;
    }







}
