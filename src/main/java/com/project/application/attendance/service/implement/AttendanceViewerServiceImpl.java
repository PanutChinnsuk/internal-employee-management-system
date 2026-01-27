package com.project.application.attendance.service.implement;

import com.project.application.attendance.AttendanceManager;
import com.project.application.attendance.service.AttendanceViewerService;
import com.project.application.attendance.service.util.AttendanceFinderService;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import com.project.api.dto.filter.AttendanceFilterDTO;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.repository.AttendanceRepository;
import com.project.infrastructure.specification.AttendanceSpecification;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AttendanceViewerServiceImpl implements AttendanceViewerService {
    private final GlobalLogger globalLogger;
    private final AttendanceRepository attendanceRepository;
    private final AttendanceSpecification attendanceSpecification;
    private final AttendanceFinderService attendanceFinderService;
    private final AttendanceManager attendanceManager;




    public AttendanceViewerServiceImpl(GlobalLogger globalLogger,
                                       AttendanceRepository attendanceRepository,
                                       AttendanceSpecification attendanceSpecification,
                                       AttendanceFinderService attendanceFinderService,
                                       AttendanceManager attendanceManager) {
        this.globalLogger = globalLogger;
        this.attendanceRepository = attendanceRepository;
        this.attendanceSpecification = attendanceSpecification;
        this.attendanceFinderService = attendanceFinderService;
        this.attendanceManager = attendanceManager;

    }


    private Map<String, Map<String, Object>> listToMapSortedViewer(final Pageable pageable) {
        List<Attendance> attendances = attendanceRepository.findAll(pageable).getContent();
        CollectionHelper.validateList(attendances);


        Map<String, Map<String, Object>> found = attendances.stream().
                collect(Collectors.toMap(
                        a -> "Attendance of Employee Id " + a.getEmployee().
                                getEmployeeId(),
                        a -> Map.of(
                                "Employee Name", a.getEmployee().getFirstName(),
                                "Employee Work Hours", a.getWorkHours()
                        ),
                        (a,b) -> a,
                        LinkedHashMap::new
                ));



        globalLogger.globalLogSetMap(found);
        return found;
    }


    private <T> Page<T> specificationViewer(final Pageable pageable,
                                                                    final Specification<Attendance> specification,
                                            final Class<T> dtoClass) {

        Page<Attendance> result = specification == null
                ? attendanceRepository.findAll(pageable)
                : attendanceRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<T> found = attendanceManager.getDTO(result,
                dtoClass);
        globalLogger.globalLogSetPage(found);
        return found;
    }





    @Override
    public Page<AttendanceInternalReadOnlyDTO> viewAllAttendance(final Pageable pageable) {
        return specificationViewer(pageable, null, AttendanceInternalReadOnlyDTO.class);
    }

    @Override
    @Cacheable(value = "attendances", key = "#attendanceId", sync = true)
    public AttendanceInternalReadOnlyDTO viewAttendanceById(final Long attendanceId) {
        Attendance attendance = attendanceFinderService.quickGetAttendance(attendanceId);

        AttendanceInternalReadOnlyDTO found = attendanceManager.getDTO(attendance);


        globalLogger.globalLog("Get attendance by id: " + attendanceId + ".",
                null, false);
        return found;
    }


    @Override
    public Map<String, Map<String, Object>> viewTopWorkHours(final Integer orderingAmount) {
        return listToMapSortedViewer(PageRequest.of(0, orderingAmount,
                Sort.Direction.DESC, "workHours"));
    }


    @Override
    public Map<String, Map<String, Object>> viewBottomWorkHours(final Integer orderingAmount) {
        return listToMapSortedViewer(PageRequest.of(0, orderingAmount,
                Sort.Direction.ASC, "workHours"));
    }

    @Override
    public Page<AttendanceInternalReadOnlyDTO> attendanceViewer(final Pageable pageable,
                                                                final AttendanceFilterDTO filter) {
        Long employeeId = filter.getEmployeeId();
        LocalDateTime clockInMin = filter.getClockInMin();
        LocalDateTime clockInMax = filter.getClockInMax();
        LocalDateTime clockOutMin = filter.getClockOutMin();
        LocalDateTime clockOutMax = filter.getClockOutMax();
        BigDecimal workHoursMin = filter.getWorkHoursMin();
        BigDecimal workHoursMax = filter.getWorkHoursMax();
        LocalDateTime withinMin = filter.getWithinMin();
        LocalDateTime withinMax = filter.getWithinMax();


        if (GenericHelper.isNotNull(clockInMin, clockInMax)) {
            RangeValidation.startDateNotAfterMaxDate(clockInMin, clockInMax);
        }

        if (GenericHelper.isNotNull(clockOutMin, clockOutMax)) {
            RangeValidation.startDateNotAfterMaxDate(clockOutMin, clockOutMax);
        }
        if (GenericHelper.isNotNull(workHoursMin, workHoursMax)) {
            RangeValidation.minNotGreaterThanMaxBigDecimal(workHoursMin, workHoursMax);
        }
        if (GenericHelper.isNotNull(withinMin, withinMax)) {
            RangeValidation.startDateNotAfterMaxDate(withinMin, withinMax);
        }

        Specification<Attendance> specification =
                attendanceSpecification.findByEmployeeId(employeeId)
                        .and(attendanceSpecification.findByClockInRange(
                                clockInMin,
                                clockInMax
                        ))
                        .and(attendanceSpecification.findByClockOutRange(
                                clockOutMin,
                                clockOutMax
                        ))
                        .and(attendanceSpecification.findByWorkHoursRange(
                                workHoursMin,
                                workHoursMax
                        ))
                        .and(attendanceSpecification.findWithinClockIn(withinMin)
                                .and(attendanceSpecification.findWithinClockOut(withinMax)));


        return specificationViewer(pageable, specification, AttendanceInternalReadOnlyDTO.class);
    }


    @Override
    @Cacheable(value = "currentEmployeeAttendance", key = "#currentEmployeeId",
            sync = true)
    public Page<AttendancePrivateReadOnlyDTO> viewAllLoggedEmployeeAttendance(final Pageable pageable,
                                                                              final Long currentEmployeeId) {
        globalLogger.globalLog("Get attendances of logged employee.",
                null, false);

        return specificationViewer(pageable,
                attendanceSpecification.findByEmployeeId(currentEmployeeId),
                AttendancePrivateReadOnlyDTO.class);
    }








}
