package com.project.application.department;

import com.project.core.AppUtils;
import com.project.infrastructure.service.EntityMapperService;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class DepartmentManager {
    private final AppUtils appUtils;
    private final DepartmentRepository departmentRepository;
    private final GlobalLogger globalLogger;
    private final EntityMapperService entityMapperService;


    public DepartmentManager(AppUtils appUtils,
                             DepartmentRepository departmentRepository,
                             GlobalLogger globalLogger,
                             EntityMapperService entityMapperService) {

        this.appUtils = appUtils;
        this.departmentRepository = departmentRepository;
        this.globalLogger = globalLogger;
        this.entityMapperService = entityMapperService;

    }



    public DepartmentReadOnlyDTO saveAndGetDTO(final Department department,
                                             final String logMessage) {
        DepartmentReadOnlyDTO saved = entityMapperService
                .globalMapper(departmentRepository.save(department),
                        DepartmentReadOnlyDTO.class);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, saved, false);
        }
        return saved;
    }

    public void deleteAndLog(final Department department,
                             final String logMessage,
                             final DepartmentReadOnlyDTO optionalDTO) {
        departmentRepository.delete(department);
        if (logMessage != null) {
            globalLogger.globalLog(logMessage, optionalDTO, false);
        }

    }

    public DepartmentReadOnlyDTO getDTO(final Department department) {
        return entityMapperService.globalMapper(
                department, DepartmentReadOnlyDTO.class
        );
    }

    public  Page<DepartmentReadOnlyDTO> getDTO(final Page<Department> page) {
        return page.map(
                d -> entityMapperService.globalMapper(
                        d, DepartmentReadOnlyDTO.class
                )
        );
    }


    public DepartmentReadOnlyDTO executeDepartmentUpdate(final Department department,
                                                     final String logMessage,
                                                     final Consumer<Department> updateField) {
        updateField.accept(department);

        return saveAndGetDTO(department, logMessage);
    }






}
