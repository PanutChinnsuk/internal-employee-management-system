package com.project.infrastructure.config;

import com.project.infrastructure.config.mapper.InternalDtoConverter;
import com.project.infrastructure.config.mapper.PrivateDtoConverter;
import com.project.api.dto.attendance.AttendanceInternalReadOnlyDTO;
import com.project.api.dto.attendance.AttendancePrivateReadOnlyDTO;
import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountInternalReadOnlyDTO;
import com.project.api.dto.useraccount.UserAccountPrivateReadOnlyDTO;
import com.project.api.dto.usersession.UserSessionInternalReadOnlyDTO;
import com.project.infrastructure.model.*;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper thisMapper = new ModelMapper();





        /// INTERNAL DTOS
        thisMapper.addConverter(InternalDtoConverter.employeeToInternalEmployeeDTO, Employee.class, EmployeeInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.attendanceToInternalAttendanceDTO, Attendance.class, AttendanceInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.auditLogToInternalAuditLogDTO, AuditLog.class, AuditLogInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.departmentToInternalDepartmentDTO, Department.class, DepartmentReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.employmentContractToInternalEmploymentContractDTO, EmploymentContract.class, EmploymentContractInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.salaryToInternalSalaryDTO, SalaryHistory.class, SalaryHistoryInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.userAccountToInternalUserAccountDTO, UserAccount.class, UserAccountInternalReadOnlyDTO.class);
        thisMapper.addConverter(InternalDtoConverter.userSessionToInternalUserSessionDTO, UserSession.class, UserSessionInternalReadOnlyDTO.class);
        /// ////


        /// PRIVATE DTOS
        thisMapper.addConverter(PrivateDtoConverter.employeeToPrivateEmployeeDTO, Employee.class, EmployeePrivateReadOnlyDTO.class);
        thisMapper.addConverter(PrivateDtoConverter.attendanceToPrivateAttendanceDTO, Attendance.class, AttendancePrivateReadOnlyDTO.class);
        thisMapper.addConverter(PrivateDtoConverter.userAccountToPrivateUserAccountDTO, UserAccount.class, UserAccountPrivateReadOnlyDTO.class);
        thisMapper.addConverter(PrivateDtoConverter.salaryToPrivateSalaryDTO, SalaryHistory.class, SalaryHistoryPrivateReadOnlyDTO.class);
        thisMapper.addConverter(PrivateDtoConverter.employmentContractToPrivateEmploymentContractDTO, EmploymentContract.class, EmploymentContractPrivateReadOnlyDTO.class);
        /// ////


        return thisMapper;

    }
}
