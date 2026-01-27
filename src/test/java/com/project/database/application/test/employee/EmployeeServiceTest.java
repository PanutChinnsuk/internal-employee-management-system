package com.project.database.application.test.employee;

import com.project.api.dto.employee.EmployeeCommonInfoUpdateDTO;
import com.project.api.dto.employee.EmployeeCreateDTO;
import com.project.api.dto.employee.EmployeeInternalInfoUpdateDTO;
import com.project.api.request.employee.*;
import com.project.application.employee.service.*;
import com.project.application.service.EmployeeService;
import com.project.core.enumlist.EmploymentStatus;
import com.project.core.enumlist.Role;
import com.project.database.application.TestHelper;
import com.project.database.application.requesttemplate.TestObjectTemplate;
import com.project.database.application.requesttemplate.employee.EmployeeObjectTemplate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock EmployeeCreateService employeeCreateService;
    @Mock EmployeeDeleteService employeeDeleteService;
    @Mock EmployeeStatusService employeeStatusService;
    @Mock EmployeeUpdateService employeeUpdateService;
    @Mock EmployeeViewerService employeeViewerService;

    @InjectMocks
    EmployeeService employeeService;


    @Test
    void create_employee_test() {
        CreateEmployeeRequest r1 = new CreateEmployeeRequest();
        r1.setEmployeeCreateDTO(EmployeeObjectTemplate.getEmployeeCreateDTO());


        when(employeeCreateService.createEmployee(any(EmployeeCreateDTO.class)))
                .thenReturn(EmployeeObjectTemplate.getEmployeeInternalDTO());

        TestHelper.assertNotNullList(employeeService.createEmployee(
                List.of(r1)
        ));

        verify(employeeCreateService)
                .createEmployee(any(EmployeeCreateDTO.class));
    }

    @Test
    void delete_employee_test() {
        EmployeeIdRequest r1 = new EmployeeIdRequest();
        r1.setEmployeeId(21L);

        when(employeeDeleteService.deleteEmployee(anyLong()))
                .thenReturn(EmployeeObjectTemplate.getEmployeeInternalDTO());

        TestHelper.assertNotNullList(employeeService.deleteEmployee(
                List.of(r1)
        ));

        verify(employeeDeleteService)
                .deleteEmployee(anyLong());

    }

    @Test
    void terminate_employee_test() {
        EmployeeIdRequest r1 = new EmployeeIdRequest();
        r1.setEmployeeId(21L);

        when(employeeStatusService.terminateEmployee(anyLong()))
                .thenReturn(EmployeeObjectTemplate.getEmployeeInternalDTO());

        TestHelper.assertNotNullList(employeeService.terminateEmployee(
                List.of(r1)
        ));

        verify(employeeStatusService)
                .terminateEmployee(anyLong());

    }

    @Test
    void unterminate_employee_test() {
        EmployeeIdRequest r1 = new EmployeeIdRequest();
        r1.setEmployeeId(21L);

        when(employeeStatusService.unterminateEmployee(anyLong()))
                .thenReturn(EmployeeObjectTemplate.getEmployeeInternalDTO());

        TestHelper.assertNotNullList(employeeService.unterminateEmployee(
                List.of(r1)
        ));

        verify(employeeStatusService)
                .unterminateEmployee(anyLong());

    }

    @Test
    void update_employee_role_test() {
        UpdateEmployeeRoleRequest r1 = new UpdateEmployeeRoleRequest();
        r1.setEmployeeId(17L);
        r1.setRole(Role.EMPLOYEE);

        when(employeeUpdateService.updateEmployeeRole(anyLong(), any(Role.class)))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.updateEmployeeRole(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeRole(anyLong(), any(Role.class));
    }

    @Test
    void intention_update_employee_hire_date_test() {
        IntentionalUpdateEmployeeHireDateRequest r1 = new IntentionalUpdateEmployeeHireDateRequest();
        r1.setEmployeeId(21L);
        r1.setNewHireDate(LocalDate.now());

        when(employeeUpdateService.intentionalUpdateEmployeeHireDate(
                anyLong(),any(LocalDate.class)
        )).thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.intentionalUpdateEmployeeHireDate(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .intentionalUpdateEmployeeHireDate(anyLong(), any(LocalDate.class));

    }

    @Test
    void update_employee_manager_test() {
        UpdateEmployeeManagerRequest r1 = new UpdateEmployeeManagerRequest();
        r1.setEmployeeId(12L);
        r1.setManagerId(4L);

        when(employeeUpdateService.updateEmployeeManager(anyLong(),anyLong()))
                .thenReturn(TestObjectTemplate.getUpdateMap());


        TestHelper.assertNotNullList(employeeService.updateEmployeeManager(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeManager(anyLong(), anyLong());

    }

    @Test
    void update_employee_department_test() {
        UpdateEmployeeDepartmentRequest r1 = new UpdateEmployeeDepartmentRequest();
        r1.setEmployeeId(12L);
        r1.setDepartmentId(4L);

        when(employeeUpdateService.updateEmployeeDepartment(anyLong(),anyLong()))
                .thenReturn(TestObjectTemplate.getUpdateMap());


        TestHelper.assertNotNullList(employeeService.updateEmployeeDepartment(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeDepartment(anyLong(), anyLong());

    }

    @Test
    void unassign_employee_manager_test() {
        EmployeeIdRequest r1 = new EmployeeIdRequest();
        r1.setEmployeeId(21L);

        when(employeeUpdateService.unassignEmployeeManager(anyLong()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.unassignEmployeeManager(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .unassignEmployeeManager(anyLong());

    }

    @Test
    void unassign_employee_department_test() {
        EmployeeIdRequest r1 = new EmployeeIdRequest();
        r1.setEmployeeId(21L);

        when(employeeUpdateService.unassignEmployeeDepartment(anyLong()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.unassignEmployeeDepartment(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .unassignEmployeeDepartment(anyLong());

    }

    @Test
    void update_employee_profile_url_test() {
        UpdateEmployeeProfilePhotoUrlRequest r1 = new UpdateEmployeeProfilePhotoUrlRequest();
        r1.setEmployeeId(21L);
        r1.setNewProfileUrl("newurl///.whateverass");

        when(employeeUpdateService.updateEmployeeProfilePhotoUrl(anyLong(), anyString()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.updateEmployeeProfilePhotoUrl(
                List.of(r1)
        ));


        verify(employeeUpdateService)
                .updateEmployeeProfilePhotoUrl(anyLong(), anyString());
    }

    @Test
    void update_employee_salary_test() {
        UpdateEmployeeSalaryRequest r1 = new UpdateEmployeeSalaryRequest();
        r1.setEmployeeId(21L);
        r1.setNewSalary(BigDecimal.TEN);
        r1.setOptionalNote("ass");

        when(employeeUpdateService.updateEmployeeSalary(anyLong(), any(BigDecimal.class), anyString()))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.updateEmployeeSalary(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeSalary(anyLong(), any(BigDecimal.class), anyString());
    }

    @Test
    void update_employee_employment_status_test() {
        UpdateEmployeeEmploymentStatusRequest r1 = new UpdateEmployeeEmploymentStatusRequest();
        r1.setEmployeeId(21L);
        r1.setEmploymentStatus(EmploymentStatus.ON_LEAVE);

        when(employeeUpdateService.updateEmployeeEmploymentStatus(anyLong(), any(EmploymentStatus.class)))
                .thenReturn(TestObjectTemplate.getUpdateMap());

        TestHelper.assertNotNullList(employeeService.updateEmployeeEmploymentStatus(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeEmploymentStatus(anyLong(), any(EmploymentStatus.class));

    }


    @Test
    void update_employee_common_info_test() {
        UpdateEmployeeInfoRequest r1 = new UpdateEmployeeInfoRequest();
        r1.setEmployeeCommonInfoUpdateDTO(
                EmployeeObjectTemplate.getCommonInfoUpdateDTO()
        );

        when(employeeUpdateService.updateEmployeeInfo(any(EmployeeCommonInfoUpdateDTO.class)))
                .thenReturn(EmployeeObjectTemplate.getEmployeePrivateDTO());

        assertNotNull(employeeService.updateEmployeeInfo(r1));

        verify(employeeUpdateService)
                .updateEmployeeInfo(any(EmployeeCommonInfoUpdateDTO.class));
    }

    @Test
    void update_employee_internal_info_test() {
        UpdateEmployeeInternalInfoRequest r1 = new UpdateEmployeeInternalInfoRequest();
        r1.setEmployeeId(21L);
        r1.setEmployeeInternalInfoUpdateDTO(
                EmployeeObjectTemplate.getInternalInfoUpdateDTO()
        );

        when(employeeUpdateService.updateEmployeeInternalInfo(anyLong(),any(EmployeeInternalInfoUpdateDTO.class)))
                .thenReturn(EmployeeObjectTemplate.getEmployeeInternalDTO());

        TestHelper.assertNotNullList(employeeService.updateEmployeeInternalInfo(
                List.of(r1)
        ));

        verify(employeeUpdateService)
                .updateEmployeeInternalInfo(anyLong(),
                        any(EmployeeInternalInfoUpdateDTO.class));

    }






}
