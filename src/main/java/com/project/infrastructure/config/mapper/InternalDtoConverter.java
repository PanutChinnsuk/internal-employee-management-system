package com.project.infrastructure.config.mapper;

import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.infrastructure.model.*;

import org.modelmapper.Converter;

public final class InternalDtoConverter {
    private InternalDtoConverter() {

    }

    public static final Converter<Employee, EmployeeInternalReadOnlyDTO> employeeToInternalEmployeeDTO = ctx -> {
        Employee src = ctx.getSource();
        EmployeeInternalReadOnlyDTO dto = new EmployeeInternalReadOnlyDTO();

        dto.setEmployeeId(src.getEmployeeId());
        dto.setFirstName(src.getFirstName());
        dto.setLastName(src.getLastName());
        dto.setEmail(src.getEmail());
        dto.setPhone(src.getPhone());
        dto.setAddress(src.getAddress());
        dto.setGender(src.getGender());
        dto.setDateOfBirth(src.getDateOfBirth());
        dto.setNationalId(src.getNationalId());
        dto.setJobTitle(src.getJobTitle());
        dto.setEmploymentType(src.getEmploymentType());
        dto.setEmploymentStatus(src.getEmploymentStatus());
        dto.setHireDate(src.getHireDate());

        Employee manager = src.getManager();
        Department department = src.getDepartment();

        if (manager != null) { dto.setManagerId(manager.
                getEmployeeId());};

        if (department != null) {dto.setDepartmentId(department.
                getDepartmentId());};


        dto.setTerminationDate(src.getTerminationDate());

        dto.setSalary(src.getSalary());
        dto.setSalaryType(src.getSalaryType());
        dto.setBankAccountNumber(src.getBankAccountNumber());
        dto.setTaxIdNumber(src.getTaxIdNumber());
        dto.setProfilePhotoUrl(src.getProfilePhotoUrl());

        dto.setRegistrationDate(src.getRegistrationDate());


        return dto;
    };

    public static final Converter<Attendance, AttendanceInternalReadOnlyDTO> attendanceToInternalAttendanceDTO = ctx -> {
        Attendance src = ctx.getSource();
        AttendanceInternalReadOnlyDTO dto = new AttendanceInternalReadOnlyDTO();


        Employee employeeSrc = src.getEmployee();

        dto.setAttendanceId(src.getAttendanceId());
        dto.setEmployeeId(employeeSrc.getEmployeeId());

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setClockIn(src.getClockIn());
        dto.setClockOut(src.getClockOut());
        dto.setWorkHours(src.getWorkHours());
        dto.setNote(src.getNote());

        return dto;
    };

    public static final Converter<SalaryHistory, SalaryHistoryInternalReadOnlyDTO> salaryToInternalSalaryDTO = ctx -> {
        SalaryHistory src = ctx.getSource();
        SalaryHistoryInternalReadOnlyDTO dto = new SalaryHistoryInternalReadOnlyDTO();

        Employee employeeSrc = src.getEmployee();

        dto.setSalaryId(src.getSalaryId());
        dto.setEmployeeId(employeeSrc.getEmployeeId());

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setOldSalary(src.getOldSalary());
        dto.setNewSalary(src.getNewSalary());
        dto.setChangeBy(src.getChangeBy().getEmployeeId());
        dto.setChangeDate(src.getChangeDate());
        dto.setNote(src.getNote());

        return dto;
    };

    public static final Converter<EmploymentContract, EmploymentContractInternalReadOnlyDTO> employmentContractToInternalEmploymentContractDTO = ctx -> {
        EmploymentContract src = ctx.getSource();
        EmploymentContractInternalReadOnlyDTO dto = new EmploymentContractInternalReadOnlyDTO();

        Employee employeeSrc = src.getEmployee();

        dto.setContractId(src.getContractId());
        dto.setEmployeeId(employeeSrc.getEmployeeId());

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setContractType(src.getContractType());
        dto.setContractStatus(src.getContractStatus());
        dto.setFileUrl(src.getFileUrl());
        dto.setStartDate(src.getStartDate());
        dto.setEndDate(src.getEndDate());
        dto.setUploadedBy(src.getUploadedBy().getEmployeeId());
        dto.setUploadDate(src.getUploadDate());

        return dto;
    };

    public static final Converter<Department, DepartmentReadOnlyDTO> departmentToInternalDepartmentDTO = ctx -> {
        Department src = ctx.getSource();
        DepartmentReadOnlyDTO dto = new DepartmentReadOnlyDTO();

        dto.setDepartmentId(src.getDepartmentId());
        dto.setDepartmentName(src.getDepartmentName());
        dto.setDescription(src.getDescription());
        dto.setDepartmentStatus(src.getDepartmentStatus());

        return dto;
    };

    public static final Converter<AuditLog, AuditLogInternalReadOnlyDTO> auditLogToInternalAuditLogDTO = ctx -> {
        AuditLog src = ctx.getSource();
        AuditLogInternalReadOnlyDTO dto = new AuditLogInternalReadOnlyDTO();

        dto.setLogId(src.getLogId());

        Long userId = src.getUserId();

        if (userId!= null) {
            dto.setUserId(userId);
        }



        dto.setAction(src.getAction());
        dto.setTargetTable(src.getTargetTable());
        dto.setTargetId(src.getTargetId());
        dto.setTimestamp(src.getTimestamp());


        return dto;
    };

    public static final Converter<UserAccount, UserAccountInternalReadOnlyDTO> userAccountToInternalUserAccountDTO = ctx -> {
        UserAccount src = ctx.getSource();
        UserAccountInternalReadOnlyDTO dto = new UserAccountInternalReadOnlyDTO();

        Employee employeeSrc = src.getEmployee();

        dto.setUserId(src.getUserId());
        dto.setEmployeeId(employeeSrc.getEmployeeId());

        dto.setEmployeeFullName(ConverterHelper.getEmployeeFullName(employeeSrc));

        dto.setUserName(src.getUserName());
        dto.setAccessLevel(src.getAccessLevel());
        dto.setIsActive(src.getIsActive());
        dto.setLastLogin(src.getLastLogin());



        return dto;
    };

    public static final Converter<UserSession, UserSessionInternalReadOnlyDTO> userSessionToInternalUserSessionDTO = ctx -> {
        UserSession src = ctx.getSource();
        UserSessionInternalReadOnlyDTO dto = new UserSessionInternalReadOnlyDTO();

        dto.setSessionId(src.getSessionId());
        dto.setUserAccountId(src.getUserAccount().getUserId());
        dto.setExpireAt(src.getExpireAt());


        return dto;
    };

}
