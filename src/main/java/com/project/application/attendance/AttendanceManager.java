package com.project.application.attendance;

import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Attendance;
import com.project.infrastructure.repository.AttendanceRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class AttendanceManager {
    private final AttendanceRepository attendanceRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;


    public AttendanceManager(AttendanceRepository attendanceRepository,
                             GlobalLogger globalLogger,
                             EntityMapperService entityMapperService) {


        this.attendanceRepository = attendanceRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;
    }




    public AttendanceInternalReadOnlyDTO saveAndGetDTO(final Attendance auditLog,
                                                       final String logMessage) {
        AttendanceInternalReadOnlyDTO saved = entityMapperService
                .globalMapper(attendanceRepository.save(auditLog),
                        AttendanceInternalReadOnlyDTO.class);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }

    public AttendanceInternalReadOnlyDTO getDTO(final Attendance attendance) {
        return entityMapperService.globalMapper(
                attendance, AttendanceInternalReadOnlyDTO.class
        );
    }

    public <T> Page<T> getDTO(final Page<Attendance> page,
                              final Class<T> dtoClass) {
        return page.map(
                a -> entityMapperService.globalMapper(
                        a, dtoClass
                )
        );
    }





}
