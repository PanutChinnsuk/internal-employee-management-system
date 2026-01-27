package com.project.infrastructure.config.mapper;

import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import com.project.infrastructure.model.*;
import org.modelmapper.Converter;

public final class PrivateDtoConverter {
    private PrivateDtoConverter() {

    }

    public static final Converter<Employee, EmployeePrivateReadOnlyDTO> employeeToPrivateEmployeeDTO = ctx -> {
        Employee src = ctx.getSource();
        EmployeePrivateReadOnlyDTO dto = new EmployeePrivateReadOnlyDTO();

        dto.setEmployeeId(src.getEmployeeId());

        dto.setFullName(ConverterHelper.getEmployeeFullName(src));

        dto.setEmail(src.getEmail());
        dto.setPhone(src.getPhone());

        dto.setJobTitle(src.getJobTitle());
        dto.setEmploymentType(src.getEmploymentType());
        dto.setEmploymentStatus(src.getEmploymentStatus());
        dto.setHireDate(src.getHireDate());

        Employee manager = src.getManager();
        Department department = src.getDepartment();

        if (manager != null) {
            dto.setManagerFullName(ConverterHelper.getEmployeeFullName(manager));
        }

        if (department != null) {
            dto.setDepartmentFullName(department.getDepartmentName());
        }


        return dto;
    };

    public static final Converter<Attendance, AttendancePrivateReadOnlyDTO> attendanceToPrivateAttendanceDTO = ctx -> {
        Attendance src = ctx.getSource();
        AttendancePrivateReadOnlyDTO dto = new AttendancePrivateReadOnlyDTO();

        dto.setAttendanceId(src.getAttendanceId());

        Employee employeeSrc = src.getEmployee();

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setClockIn(src.getClockIn());
        dto.setClockOut(src.getClockOut());
        dto.setWorkHours(src.getWorkHours());
        dto.setNote(src.getNote());

        return dto;
    };

    public static final Converter<SalaryHistory, SalaryHistoryPrivateReadOnlyDTO> salaryToPrivateSalaryDTO = ctx -> {
        SalaryHistory src = ctx.getSource();
        SalaryHistoryPrivateReadOnlyDTO dto = new SalaryHistoryPrivateReadOnlyDTO();

        dto.setSalaryId(src.getSalaryId());


        Employee employeeSrc = src.getEmployee();


        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setOldSalary(src.getOldSalary());
        dto.setNewSalary(src.getNewSalary());

        dto.setChangeDate(src.getChangeDate());
        dto.setNote(src.getNote());

        return dto;
    };

    public static final Converter<EmploymentContract, EmploymentContractPrivateReadOnlyDTO> employmentContractToPrivateEmploymentContractDTO = ctx -> {
        EmploymentContract src = ctx.getSource();
        EmploymentContractPrivateReadOnlyDTO dto = new EmploymentContractPrivateReadOnlyDTO();

        dto.setContractId(src.getContractId());


        Employee employeeSrc = src.getEmployee();

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setContractType(src.getContractType());
        dto.setContractStatus(src.getContractStatus());

        dto.setStartDate(src.getStartDate());
        dto.setEndDate(src.getEndDate());

        return dto;
    };




    public static final Converter<UserAccount, UserAccountPrivateReadOnlyDTO> userAccountToPrivateUserAccountDTO = ctx -> {
        UserAccount src = ctx.getSource();
        UserAccountPrivateReadOnlyDTO dto = new UserAccountPrivateReadOnlyDTO();

        dto.setUserId(src.getUserId());


        Employee employeeSrc = src.getEmployee();

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setUserAccountName(src.getUserName());

        dto.setIsActive(src.getIsActive());




        return dto;
    };

}
