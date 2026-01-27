package com.project.application.service;

import com.project.api.request.attendance.*;
import com.project.application.attendance.service.AttendanceCreateService;
import com.project.application.attendance.service.AttendanceUpdateService;
import com.project.application.attendance.service.AttendanceViewerService;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.infrastructure.annotation.customannotation.serviceoperation.AttendanceWriteOperation;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Service
public class AttendanceService {
    private final AttendanceCreateService attendanceCreateService;
    private final AttendanceUpdateService attendanceUpdateService;
    private final AttendanceViewerService attendanceViewerService;
    private final CurrentUserService currentUserService;

    public AttendanceService(AttendanceCreateService attendanceCreateService,
                             AttendanceUpdateService attendanceUpdateService,
                             AttendanceViewerService attendanceViewerService,
                             CurrentUserService currentUserService) {
        this.attendanceCreateService = attendanceCreateService;
        this.attendanceUpdateService = attendanceUpdateService;
        this.attendanceViewerService = attendanceViewerService;
        this.currentUserService = currentUserService;
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "attendanceList", key = "#attendanceViewerRequest.attendanceFilterDTO" +
            " + '-' + (#pageable.isPaged() ? " +
            "#pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString()" +
            ": 'UNPAGED')",
    sync = true)
    public Page<AttendanceInternalReadOnlyDTO> attendanceViewer(final Pageable pageable,
                                                                final AttendanceViewerRequest
                                                        attendanceViewerRequest) {
        return attendanceViewerService.attendanceViewer(pageable,
                attendanceViewerRequest.getAttendanceFilterDTO());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allAttendances", key = "#pageable.isPaged() ? " +
            "#pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() " +
            ": 'UNPAGED'",
    sync = true)
    public Page<AttendanceInternalReadOnlyDTO> viewAllAttendance(final Pageable pageable) {
        return attendanceViewerService.viewAllAttendance(pageable);
    }


    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<AttendanceInternalReadOnlyDTO> viewAttendanceById(final List<AttendanceIdRequest>
                                                          attendanceIdRequests) {
        Function<AttendanceIdRequest, AttendanceInternalReadOnlyDTO> f = r ->
                attendanceViewerService.viewAttendanceById(
                        r.getAttendanceId()
                );

        return StreamMapper.map(attendanceIdRequests, f);
    }

    @Transactional(readOnly = true)
    public Page<AttendancePrivateReadOnlyDTO> viewAllLoggedEmployeeAttendance(final Pageable pageable) {
        return attendanceViewerService.viewAllLoggedEmployeeAttendance(pageable,
                currentUserService.getCurrentLoggedEmployeeId());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "descendingAttendances", key = "#attendanceLeaderboardViewRequest." +
            "orderingAmount", sync = true)
    public Map<String, Map<String, Object>> viewTopWorkHours(final AttendanceLeaderboardViewRequest
                                                             attendanceLeaderboardViewRequest) {
        return attendanceViewerService.viewTopWorkHours(
                attendanceLeaderboardViewRequest.getOrderingAmount()
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "ascendingAttendances", key = "#attendanceLeaderboardViewRequest." +
            "orderingAmount", sync = true)
    public Map<String, Map<String, Object>> viewBottomWorkHours(final AttendanceLeaderboardViewRequest
                                                                     attendanceLeaderboardViewRequest) {
        return attendanceViewerService.viewBottomWorkHours(
                attendanceLeaderboardViewRequest.getOrderingAmount()
        );
    }

    @AttendanceWriteOperation
    public List<AttendanceInternalReadOnlyDTO> createAttendance(final List<CreateAttendanceRequest>
                                                        createAttendanceRequests) {
        Function<CreateAttendanceRequest, AttendanceInternalReadOnlyDTO> f = r ->
                attendanceCreateService.createAttendance(
                        r.getAttendanceCreateDTO()
                );

        return StreamMapper.map(createAttendanceRequests, f);
    }

    @AttendanceWriteOperation
    public List<AttendanceInternalReadOnlyDTO> forcedUpdateAttendance(final List<ForcedUpdateAttendanceRequest>
                                                              forcedUpdateAttendanceRequests) {
        Function<ForcedUpdateAttendanceRequest, AttendanceInternalReadOnlyDTO> f = r ->
                attendanceUpdateService.forcedUpdateAttendance(
                        r.getAttendanceId(),
                        r.getAttendanceForcedUpdateDTO()
                );

        return StreamMapper.map(forcedUpdateAttendanceRequests, f);
    }
}
