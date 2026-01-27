package com.project.api.controller.attendance;


import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import com.project.application.service.AttendanceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/myAttendances")
    public ResponseEntity<Page<AttendancePrivateReadOnlyDTO>> viewAllLoggedEmployeeAttendance(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(attendanceService.viewAllLoggedEmployeeAttendance(pageable));
    }
}
