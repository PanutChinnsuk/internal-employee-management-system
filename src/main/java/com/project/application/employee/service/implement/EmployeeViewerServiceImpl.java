package com.project.application.employee.service.implement;

import com.project.core.enumlist.*;
import com.project.application.employee.EmployeeManager;
import com.project.application.employee.service.EmployeeViewerService;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import com.project.api.dto.filter.EmployeeFilterDTO;
import com.project.core.exception.NotFound;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.repository.EmployeeRepository;
import com.project.infrastructure.specification.EmployeeSpecification;
import com.project.infrastructure.CollectionHelper;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmployeeViewerServiceImpl implements EmployeeViewerService {
    private final GlobalLogger globalLogger;
    private final EmployeeRepository employeeRepository;
    private final EmployeeSpecification employeeSpecification;
    private final EmployeeFinderService employeeFinderService;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmployeeManager employeeManager;



    public EmployeeViewerServiceImpl(GlobalLogger globalLogger,
                                     EmployeeRepository employeeRepository,
                                     EmployeeSpecification employeeSpecification,
                                     EmployeeFinderService employeeFinderService,
                                     EmploymentContractValidatorService employmentContractValidatorService,
                                     EmployeeManager employeeManager) {
        this.globalLogger = globalLogger;
        this.employeeRepository = employeeRepository;
        this.employeeSpecification = employeeSpecification;
        this.employeeFinderService = employeeFinderService;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employeeManager = employeeManager;

    }

    private Map<String, Map<String, Object>> listToMapSortedViewer(final Pageable pageable) {
        List<Employee> result = employeeRepository.findAll(pageable).getContent();
        CollectionHelper.validateList(result);

        Map<String, Map<String, Object>> found = result.stream().collect(Collectors.toMap(
                e -> "Employee id " + e.getEmployeeId(),
                e -> Map.of(
                        "Employee name", e.getFirstName(),
                        "Employee salary", e.getSalary()
                ),
                (a,b) -> a,
                LinkedHashMap::new
        ));


        globalLogger.globalLogSetMap(found);
        return found;
    }



    private <T> T singleViewer(final Long employeeId,
                               final Class<T> dtoClass) {
        Employee employee = employeeFinderService.quickGetEmployee(employeeId);
        T found = employeeManager.getDTO(employee,
                dtoClass);

        return found;
    }


    private Page<EmployeeInternalReadOnlyDTO> specificationViewer(final Pageable pageable,
                                                                  final Specification<Employee> specification) {


        Page<Employee> result = specification == null
                ? employeeRepository.findAll(pageable)
                : employeeRepository.findAll(specification, pageable);

        CollectionHelper.validatePage(result);

        Page<EmployeeInternalReadOnlyDTO> found = employeeManager.getDTO(result);


        globalLogger.globalLogSetPage(found);
        return found;


    }


    @Override
    public Page<EmployeeInternalReadOnlyDTO> employeeViewer(final Pageable pageable,
                                                            final EmployeeFilterDTO filter) {
        String firstName = filter.getFirstName();
        String lastName = filter.getLastName();
        Gender gender = filter.getGender();
        String jobTitle = filter.getJobTitle();
        ContractType employmentType = filter.getEmploymentType();
        EmploymentStatus employmentStatus = filter.getEmploymentStatus();
        LocalDate hireDateMin = filter.getHireDateMin();
        LocalDate hireDateMax = filter.getHireDateMax();
        LocalDate terminationDateMin = filter.getTerminationDateMin();
        LocalDate terminationDateMax = filter.getTerminationDateMax();
        Long managerId = filter.getManagerId();
        Long departmentId = filter.getDepartmentId();
        BigDecimal salaryMin = filter.getSalaryMin();
        BigDecimal salaryMax = filter.getSalaryMax();
        SalaryType salaryType = filter.getSalaryType();
        Role role = filter.getRole();
        LocalDateTime registrationDateMin = filter.getRegistrationDateMin();
        LocalDateTime registrationDateMax = filter.getRegistrationDateMax();
        LocalDateTime updatedDateMin = filter.getUpdatedDateMin();
        LocalDateTime updatedDateMax = filter.getUpdatedDateMax();


        if (GenericHelper.isNotNull(hireDateMin, hireDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(hireDateMin, hireDateMax);
        }
        if (GenericHelper.isNotNull(terminationDateMin, terminationDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(terminationDateMin, terminationDateMax);
        }
        if (GenericHelper.isNotNull(salaryMin, salaryMax)) {
            RangeValidation.minNotGreaterThanMaxBigDecimal(salaryMin, salaryMax);
        }
        if (GenericHelper.isNotNull(registrationDateMin, registrationDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(registrationDateMin, registrationDateMax);
        }
        if (GenericHelper.isNotNull(updatedDateMin, updatedDateMax)) {
            RangeValidation.startDateNotAfterMaxDate(updatedDateMin, updatedDateMax);
        }

        Specification<Employee> specification =
                employeeSpecification.findByFirstName(firstName)
                        .and(employeeSpecification.findByLastName(lastName))
                        .and(employeeSpecification.findByGender(gender))
                        .and(employeeSpecification.findByJobTitle(jobTitle))
                        .and(employeeSpecification.findByEmploymentType(employmentType))
                        .and(employeeSpecification.findByEmploymentStatus(employmentStatus))
                        .and(employeeSpecification.findByHireDateRange(
                                hireDateMin,
                                hireDateMax
                        ))
                        .and(employeeSpecification.findByTerminationDateRange(
                                terminationDateMin,
                                terminationDateMax
                        ))
                        .and(employeeSpecification.findByManagerIdSpec(managerId))
                        .and(employeeSpecification.findByDepartmentId(departmentId))
                        .and(employeeSpecification.findBySalaryRange(
                                salaryMin,
                                salaryMax
                        ))
                        .and(employeeSpecification.findBySalaryType(salaryType))
                        .and(employeeSpecification.findByRole(role))
                        .and(employeeSpecification.findByRegistrationDateRange(
                                registrationDateMin,
                                registrationDateMax
                        ))
                        .and(employeeSpecification.findByUpdatedDateRange(
                                updatedDateMin,
                                updatedDateMax
                        ));

        return specificationViewer(pageable, specification);
    }





    @Override
    public Map<String, Map<String, Object>> viewEmployeeByTopSalary(final Integer orderingAmount) {
        return listToMapSortedViewer(PageRequest.of(0, orderingAmount,
                Sort.Direction.DESC,
                "salary"));

    }


    @Override
    public Map<String, Map<String, Object>> viewEmployeeByBottomSalary(final Integer orderingAmount) {
        return listToMapSortedViewer(PageRequest.of(0, orderingAmount,
                Sort.Direction.ASC,
                "salary"));
    }

    @Override
    public Page<EmployeeInternalReadOnlyDTO> viewAllEmployee(final Pageable pageable) {
        return specificationViewer(pageable, null);
    }


    @Override
    @Cacheable(value = "employees", key = "#employeeId",
            sync = true)
    public EmployeeInternalReadOnlyDTO viewEmployeeById(final Long employeeId) {
        globalLogger.globalLog("Get employee by id: " + employeeId + ".",
                null, false);
        return singleViewer(employeeId, EmployeeInternalReadOnlyDTO.class);

    }

    @Override
    @Cacheable(value = "currentEmployee", key = "#currentEmployeeId",
            sync = true)
    public EmployeePrivateReadOnlyDTO viewCurrentLoggedEmployee(Long currentEmployeeId) {
        globalLogger.globalLog("Get logged employee.",
                null, false);
        return singleViewer(currentEmployeeId,
                EmployeePrivateReadOnlyDTO.class);

    }

    @Override
    @Cacheable(value = "currentEmployeeManager", key = "#currentEmployeeId",
            sync = true)
    public EmployeePrivateReadOnlyDTO viewCurrentManagerOfLoggedEmployee(Long currentEmployeeId) {
        Employee currentEmployee = employeeFinderService.quickGetEmployee(
                currentEmployeeId
        );

        Employee manager = currentEmployee.getManager();

        if (manager == null) {
            throw new NotFound("Employee don't have a manager.");
        }

        globalLogger.globalLog("Get manager of logged employee.",
                null, false);
        return employeeManager.getDTO(manager, EmployeePrivateReadOnlyDTO.class);
    }
















}
