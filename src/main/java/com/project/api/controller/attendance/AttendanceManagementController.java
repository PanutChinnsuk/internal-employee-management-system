package com.project.api.controller.attendance;


import com.project.api.request.attendance.*;
import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.application.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/attendanceManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class AttendanceManagementController {
    private final AttendanceService attendanceService;

    public AttendanceManagementController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<AttendanceInternalReadOnlyDTO>> attendanceViewer(@PageableDefault Pageable pageable,
                                                                                @Valid @RequestBody AttendanceViewerRequest
                                                                                       attendanceViewerRequest) {
        return ResponseEntity.ok(attendanceService.attendanceViewer(pageable,
                attendanceViewerRequest));
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<AttendanceInternalReadOnlyDTO>> viewAllAttendance(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(attendanceService.viewAllAttendance(pageable));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<AttendanceInternalReadOnlyDTO>> viewAttendanceById(@RequestBody @NotEmptyList List<@Valid AttendanceIdRequest>
                                                                                       attendanceIdRequests) {
        return ResponseEntity.ok(attendanceService.viewAttendanceById(attendanceIdRequests));
    }

    @PostMapping("/viewTopWorkHours")
    public ResponseEntity<Map<String, Map<String, Object>>> viewTopWorkHours(@Valid @RequestBody AttendanceLeaderboardViewRequest
                                                                                       attendanceLeaderboardViewRequest) {
        return ResponseEntity.ok(attendanceService.viewTopWorkHours(attendanceLeaderboardViewRequest));
    }

    @PostMapping("/viewBottomWorkHours")
    public ResponseEntity<Map<String, Map<String, Object>>> viewBottomWorkHours(@Valid @RequestBody AttendanceLeaderboardViewRequest
                                                                                     attendanceLeaderboardViewRequest) {
        return ResponseEntity.ok(attendanceService.viewBottomWorkHours(attendanceLeaderboardViewRequest));
    }

    @PostMapping("/create")
    public ResponseEntity<List<AttendanceInternalReadOnlyDTO>> createAttendance(@RequestBody @NotEmptyList List<@Valid CreateAttendanceRequest>
                                                                           createAttendanceRequests) {
        return ResponseEntity.ok(attendanceService
                .createAttendance(createAttendanceRequests));
    }

    @PutMapping("/update")
    public ResponseEntity<List<AttendanceInternalReadOnlyDTO>> forcedUpdateAttendance(@RequestBody @NotEmptyList List<@Valid ForcedUpdateAttendanceRequest>
                                                                                   forcedUpdateAttendanceRequests) {
        return ResponseEntity.ok(attendanceService
                .forcedUpdateAttendance(forcedUpdateAttendanceRequests));
    }
}
