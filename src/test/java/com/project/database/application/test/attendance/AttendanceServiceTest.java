package com.project.database.application.test.attendance;

import com.project.api.dto.attendance.AttendanceCreateDTO;
import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.request.attendance.CreateAttendanceRequest;
import com.project.api.request.attendance.ForcedUpdateAttendanceRequest;
import com.project.application.attendance.service.AttendanceCreateService;
import com.project.application.attendance.service.AttendanceUpdateService;
import com.project.application.attendance.service.AttendanceViewerService;
import com.project.application.service.AttendanceService;
import com.project.database.application.TestHelper;
import com.project.database.application.requesttemplate.attendance.AttendanceObjectTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceServiceTest {
    @Mock AttendanceCreateService attendanceCreateService;
    @Mock AttendanceUpdateService attendanceUpdateService;
    @Mock AttendanceViewerService attendanceViewerService;


    @InjectMocks
    AttendanceService attendanceService;



    @Test
    void create_attendance_test() {
        AttendanceCreateDTO createDTO = AttendanceObjectTemplate.
                getAttendanceCreateDTO(17L,
                        LocalDateTime.now().minus(1, ChronoUnit.HOURS),
                        LocalDateTime.now(),
                        BigDecimal.valueOf(10),
                        "text");

        CreateAttendanceRequest r1 = new CreateAttendanceRequest();
        r1.setAttendanceCreateDTO(createDTO);

        when(attendanceCreateService.createAttendance(any(AttendanceCreateDTO.class)))
                .thenReturn(AttendanceObjectTemplate.getAttendanceInternalDTO());

        TestHelper.assertNotNullList(attendanceService.createAttendance(
                List.of(r1)
        ));

        verify(attendanceCreateService).createAttendance(
                any(AttendanceCreateDTO.class)
        );

    }


    @Test
    void forced_update_with_bulk_request() {
        AttendanceForcedUpdateDTO forcedUpdateDTO =
                AttendanceObjectTemplate.getAttendanceForcedUpdateDTO(
                        17l,
                        LocalDateTime.now().minus(5, ChronoUnit.HOURS),
                        LocalDateTime.now(),
                        BigDecimal.ONE,
                        null
                );

        ForcedUpdateAttendanceRequest r1 = new ForcedUpdateAttendanceRequest();
        r1.setAttendanceId(1L);
        r1.setAttendanceForcedUpdateDTO(forcedUpdateDTO);

        when(attendanceUpdateService.forcedUpdateAttendance(anyLong(),
                any(AttendanceForcedUpdateDTO.class)))
                .thenReturn(AttendanceObjectTemplate.getAttendanceInternalDTO());


        TestHelper.assertNotNullList(attendanceService.forcedUpdateAttendance(
                List.of(r1)
        ));

        verify(attendanceUpdateService).forcedUpdateAttendance(anyLong(),
                any(AttendanceForcedUpdateDTO.class));
    }


}
