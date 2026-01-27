package com.project.application.attendance.service;

import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import com.project.api.dto.filter.AttendanceFilterDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface AttendanceViewerService {
    Page<AttendanceInternalReadOnlyDTO> viewAllAttendance(final org.springframework.data.domain.Pageable pageable);

    AttendanceInternalReadOnlyDTO viewAttendanceById(final Long attendanceId);

    Map<String, Map<String, Object>> viewTopWorkHours(final Integer orderingAmount);

    Map<String, Map<String, Object>> viewBottomWorkHours(final Integer orderingAmount);

    Page<AttendanceInternalReadOnlyDTO> attendanceViewer(final org.springframework.data.domain.Pageable pageable,
                                                         final AttendanceFilterDTO filter);

    Page<AttendancePrivateReadOnlyDTO> viewAllLoggedEmployeeAttendance(Pageable pageable,
                                                                       Long currentEmployeeId);

}
