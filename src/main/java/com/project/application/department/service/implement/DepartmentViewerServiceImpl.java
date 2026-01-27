package com.project.application.department.service.implement;

import com.project.application.department.DepartmentManager;
import com.project.application.department.service.DepartmentViewerService;
import com.project.application.department.service.util.DepartmentFinderService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.core.enumlist.DepartmentStatus;
import com.project.api.dto.filter.DepartmentFilterDTO;
import com.project.core.exception.NotFound;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.repository.DepartmentRepository;
import com.project.infrastructure.specification.DepartmentSpecification;
import com.project.infrastructure.CollectionHelper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class DepartmentViewerServiceImpl implements DepartmentViewerService {
    private final GlobalLogger globalLogger;
    private final DepartmentRepository departmentRepository;
    private final DepartmentSpecification departmentSpecification;
    private final DepartmentFinderService departmentFinderService;
    private final DepartmentManager departmentManager;
    private final EmployeeFinderService employeeFinderService;

    public DepartmentViewerServiceImpl(GlobalLogger globalLogger,
                                       DepartmentRepository departmentRepository,
                                       DepartmentSpecification departmentSpecification,
                                       DepartmentFinderService departmentFinderService,
                                       DepartmentManager departmentManager,
                                       EmployeeFinderService employeeFinderService) {
        this.globalLogger = globalLogger;
        this.departmentRepository = departmentRepository;
        this.departmentSpecification = departmentSpecification;
        this.departmentFinderService = departmentFinderService;
        this.departmentManager = departmentManager;
        this.employeeFinderService = employeeFinderService;
    }





    private Page<DepartmentReadOnlyDTO> specificationViewer(final Pageable pageable,
                                                            final Specification<Department> specification) {

        Page<Department> result = specification == null
                ? departmentRepository.findAll(pageable)
                : departmentRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<DepartmentReadOnlyDTO> found = departmentManager.getDTO(result);



        globalLogger.globalLogSetPage(found);
        return found;
    }


    @Override
    public Page<DepartmentReadOnlyDTO> viewAllDepartment(final Pageable pageable) {
        return specificationViewer(pageable, null);
    }


    @Override
    public Page<DepartmentReadOnlyDTO> departmentViewer(final Pageable pageable,
                                                        final DepartmentFilterDTO filter) {
        String departmentName = filter.getDepartmentName();
        String description = filter.getDescription();
        DepartmentStatus departmentStatus = filter.getDepartmentStatus();


        Specification<Department> specification = departmentSpecification
                .findByDepartmentName(departmentName)
                .and(departmentSpecification.findByDescription(description))
                .and(departmentSpecification.findByDepartmentStatus(departmentStatus));


        return specificationViewer(pageable, specification);


    }

    @Override
    @Cacheable(value = "departments", key = "#departmentId",
            sync = true)
    public DepartmentReadOnlyDTO viewDepartmentById(final Long departmentId) {
        Department department = departmentFinderService.quickGetDepartment(departmentId);

        DepartmentReadOnlyDTO dto = departmentManager.getDTO(department);

        globalLogger.globalLog("Get department by id: " + departmentId + ".", null, false);
        return dto;
    }

    @Override
    @Cacheable(value = "currentDepartment", key = "#currentEmployeeId",
            sync = true)
    public DepartmentReadOnlyDTO viewCurrentLoggedDepartment(final Long currentEmployeeId) {

        Employee currentEmployee = employeeFinderService.getActiveEmployee(
               currentEmployeeId);

        Department department = currentEmployee.getDepartment();

        if (department == null) {
            throw new NotFound("Employee have no department.");
        }

        globalLogger.globalLog("Get logged department.",
                null, false);

        return departmentManager.getDTO(departmentFinderService.quickGetDepartment(
                department.getDepartmentId()));

    }





}
