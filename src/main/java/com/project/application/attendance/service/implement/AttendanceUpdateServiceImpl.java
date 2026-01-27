package com.project.application.attendance.service.implement;

import com.project.core.AppUtils;
import com.project.application.attendance.AttendanceManager;
import com.project.application.attendance.service.AttendanceUpdateService;
import com.project.application.attendance.service.util.AttendanceFinderService;
import com.project.application.attendance.service.util.AttendanceValidatorService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.model.Employee;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class AttendanceUpdateServiceImpl implements AttendanceUpdateService {
    private final AppUtils appUtils;
    private final EmployeeFinderService employeeFinderService;
    private final AttendanceFinderService attendanceFinderService;
    private final AttendanceValidatorService attendanceValidatorService;
    private final AttendanceManager attendanceManager;


    public AttendanceUpdateServiceImpl(AppUtils appUtils,
                                       EmployeeFinderService employeeFinderService,
                                       AttendanceFinderService attendanceFinderService,
                                       AttendanceValidatorService attendanceValidatorService,
                                       AttendanceManager attendanceManager) {
        this.appUtils = appUtils;
        this.employeeFinderService = employeeFinderService;
        this.attendanceFinderService = attendanceFinderService;
        this.attendanceValidatorService = attendanceValidatorService;
        this.attendanceManager = attendanceManager;
    }





    @Override
    @Audit(action = "FORCE_UPDATE_ATTENDANCE", targetTable = AuditLogTargetTables.Attendance)
    public AttendanceInternalReadOnlyDTO forcedUpdateAttendance(@TargetAuditId final Long attendanceId,
                                                                final AttendanceForcedUpdateDTO attendanceForcedUpdateDTO) {
        Long employeeId = attendanceForcedUpdateDTO.getEmployeeId();
        LocalDateTime clockIn = attendanceForcedUpdateDTO.getClockIn();
        LocalDateTime clockOut = attendanceForcedUpdateDTO.getClockOut();
        BigDecimal workHours = attendanceForcedUpdateDTO.getWorkHours();
        String note = attendanceForcedUpdateDTO.getNote();

        Attendance attendance = attendanceFinderService.quickGetAttendance(attendanceId);

        LocalDateTime finalClockIn = appUtils.getEffectiveDate(clockIn,
                attendance.getClockIn());
        LocalDateTime finalClockOut = appUtils.getEffectiveDate(clockOut,
                attendance.getClockOut());

        RangeValidation.startDateNotAfterMaxDate(finalClockIn, finalClockOut);

        attendanceValidatorService.validateClockInEmployeeHireDate(finalClockIn,
                attendance.getEmployee().getHireDate());

        if (employeeId != null) {
            Employee employee = employeeFinderService.getActiveEmployee(employeeId);
            attendance.changeEmployee(employee);
        }

        if (clockOut != null) {attendance.changeClockOut(finalClockOut);}

        if (clockIn != null) {attendance.changeClockIn(finalClockIn);}



        if (workHours != null) {attendance.changeWorkHours(workHours);}

        if (note != null) {attendance.changeNote(note);}

        return attendanceManager.saveAndGetDTO(attendance,
                "Forced updated attendance id of " +
                        attendanceId + ".");
    }





}
