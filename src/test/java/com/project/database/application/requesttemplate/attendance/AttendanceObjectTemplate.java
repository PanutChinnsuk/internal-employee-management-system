package com.project.database.application.requesttemplate.attendance;

import com.project.api.dto.attendance.AttendanceCreateDTO;
import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public final class AttendanceObjectTemplate {

    public static final AttendanceCreateDTO getAttendanceCreateDTO(Long forWho,
                                                                LocalDateTime cIn,
                                                                LocalDateTime cOut,
                                                                BigDecimal wH,
                                                                String note) {
        AttendanceCreateDTO createDTO = new AttendanceCreateDTO();
        createDTO.setEmployeeId(forWho);
        createDTO.setClockIn(cIn);
        createDTO.setClockOut(cOut);
        createDTO.setWorkHours(wH);
        createDTO.setNote(note);


        return createDTO;
    }

    public static final AttendanceInternalReadOnlyDTO getAttendanceInternalDTO(
    ) {
        return new AttendanceInternalReadOnlyDTO();
    }

    public static final AttendanceForcedUpdateDTO getAttendanceForcedUpdateDTO(Long forWho,
                                                                LocalDateTime cIn,
                                                                LocalDateTime cOut,
                                                                BigDecimal wH,
                                                                String note) {
        AttendanceForcedUpdateDTO dto = new AttendanceForcedUpdateDTO();
        dto.setEmployeeId(forWho);
        dto.setClockIn(cIn);
        dto.setClockOut(cOut);
        dto.setWorkHours(wH);
        dto.setNote(note);

        return dto;
    }




}
