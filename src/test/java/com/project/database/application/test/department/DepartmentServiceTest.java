package com.project.database.application.test.department;

import com.project.api.dto.attendance.AttendanceForcedUpdateDTO;
import com.project.api.dto.department.DepartmentCreateDTO;
import com.project.api.dto.department.DepartmentUpdateDTO;
import com.project.api.request.department.CreateDepartmentRequest;
import com.project.api.request.department.DepartmentIdRequest;
import com.project.api.request.department.UpdateDepartmentRequest;
import com.project.application.department.service.*;
import com.project.application.service.DepartmentService;
import com.project.database.application.TestHelper;
import com.project.database.application.requesttemplate.department.DepartmentObjectTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {
    @Mock DepartmentCreateService departmentCreateService;
    @Mock DepartmentDeleteService departmentDeleteService;
    @Mock DepartmentStatusService departmentStatusService;
    @Mock DepartmentUpdateService departmentUpdateService;
    @Mock DepartmentViewerService departmentViewerService;

    @InjectMocks
    DepartmentService departmentService;


    @Test
    void create_department_test() {
        CreateDepartmentRequest r1 = new CreateDepartmentRequest();
        r1.setDepartmentCreateDTO(DepartmentObjectTemplate
                .getDepartmentCreateDTO("dName", "dDes"));

        when(departmentCreateService.createDepartment(any(DepartmentCreateDTO.class)))
                .thenReturn(DepartmentObjectTemplate.getDepartmentDTO());

        TestHelper.assertNotNullList(departmentService.createDepartment(
                List.of(r1)
        ));

        verify(departmentCreateService)
                .createDepartment(any(DepartmentCreateDTO.class));
    }

    @Test
    void delete_department_test() {
        DepartmentIdRequest r1 = new DepartmentIdRequest();
        r1.setDepartmentId(4L);

        when(departmentDeleteService.deleteDepartment(anyLong()))
                .thenReturn(DepartmentObjectTemplate.getDepartmentDTO());

        TestHelper.assertNotNullList(departmentService.deleteDepartment(
                List.of(r1)
        ));

        verify(departmentDeleteService)
                .deleteDepartment(anyLong());
    }

    @Test
    void archive_department_test() {
        DepartmentIdRequest r1 = new DepartmentIdRequest();
        r1.setDepartmentId(4L);

        when(departmentStatusService.archiveDepartment(anyLong()))
                .thenReturn(DepartmentObjectTemplate.getDepartmentDTO());

        TestHelper.assertNotNullList(departmentService.archiveDepartment(
                List.of(r1))
        );

        verify(departmentStatusService)
                .archiveDepartment(anyLong());
    }

    @Test
    void unarchive_department_test() {
        DepartmentIdRequest r1 = new DepartmentIdRequest();
        r1.setDepartmentId(4L);

        when(departmentStatusService.unArchiveDepartment(anyLong()))
                .thenReturn(DepartmentObjectTemplate.getDepartmentDTO());

        TestHelper.assertNotNullList(departmentService.unArchiveDepartment(
                List.of(r1)
        ));

        verify(departmentStatusService)
                .unArchiveDepartment(anyLong());
    }

    @Test
    void update_department_test() {
        UpdateDepartmentRequest r1 = new UpdateDepartmentRequest();
        r1.setDepartmentId(4L);
        r1.setDepartmentUpdateDTO(DepartmentObjectTemplate.getDepartmentUpdateDTO(
                "udName", "udDes"
        ));


        when(departmentUpdateService.updateDepartment(anyLong(),
                any(DepartmentUpdateDTO.class)))
                .thenReturn(DepartmentObjectTemplate.getDepartmentDTO());

        TestHelper.assertNotNullList(departmentService.updateDepartment(
                List.of(r1)
        ));

        verify(departmentUpdateService)
                .updateDepartment(anyLong(), any(DepartmentUpdateDTO.class));
    }


}
