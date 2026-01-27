package com.project.application.employee;

import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Consumer;

@Service
public class EmployeeManager {
    private final EmployeeRepository employeeRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;


    public EmployeeManager(EmployeeRepository employeeRepository,
                           GlobalLogger globalLogger,
                           EntityMapperService entityMapperService) {

        this.employeeRepository = employeeRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;

    }



    public <T> T saveAndGetDTO(final Employee employee,
                                                     final String logMessage,
                               final Class<T> dtoClass) {
        T saved = entityMapperService
                .globalMapper(employeeRepository.save(employee),
                        dtoClass);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }

    public void deleteAndLog(final Employee employee,
                             final String logMessage,
                             final EmployeeInternalReadOnlyDTO optionalDTO) {
        employeeRepository.delete(employee);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, optionalDTO, false);
        }

    }

    public <T> T getDTO(final Employee employee,
                        final Class<T> dtoClass) {
        return entityMapperService.globalMapper(
                employee, dtoClass
        );
    }

    public Page<EmployeeInternalReadOnlyDTO> getDTO(final Page<Employee> page) {
        return page.map(
                e -> entityMapperService.globalMapper(
                        e,EmployeeInternalReadOnlyDTO.class
                )
        );
    }


    public ContractStatus getContractStatusAccordingly(final LocalDate startDate,
                                                       final LocalDate endDate) {
        LocalDate now = LocalDate.now();

        boolean isPending = now.isBefore(startDate);
        boolean isActive = (now.isAfter(startDate) || now.isEqual(startDate)) &&
                now.isBefore(endDate);

        boolean isExpired = now.isAfter(endDate) || now.isEqual(endDate);

        ContractStatus returnStatus = ContractStatus.SUSPENDED;

        if (isPending) {
            returnStatus = ContractStatus.PENDING;
        }else if (isActive) {
            returnStatus = ContractStatus.ACTIVE;
        }else if (isExpired) {
            returnStatus = ContractStatus.EXPIRED;
        }

        return returnStatus;
    }




    public <T> Map<String, Object> executeEmployeeUpdate(final Employee employee,
                                             final T value,
                                             final Consumer<Employee> updatedField,
                                             final String fieldName) {
        Object logValue = value;
        if ("password".equalsIgnoreCase(fieldName)) {
            logValue = "[PROTECTED]";
        }
        updatedField.accept(employee);

        employeeRepository.save(employee);

        String logMessage = "Updated employee id " + employee.getEmployeeId() +
                " " + fieldName + ":"
                + logValue + ".";

        return globalLogger.logAndReturnUpdatedMap("Employee id " +
                        employee.getEmployeeId(),
                "New " + fieldName + ": " + logValue,
                logMessage);

    }


    public EmployeeInternalReadOnlyDTO executeEmployeeUpdate(final Employee employee,
                                                             final String logMessage,
                                                             final List<Consumer<Employee>> updateField) {
        updateField.forEach(c -> c.accept(employee));

        return saveAndGetDTO(employee, logMessage,
                EmployeeInternalReadOnlyDTO.class);
    }
















}
