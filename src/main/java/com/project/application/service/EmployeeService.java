package com.project.application.service;

import com.project.api.request.employee.*;
import com.project.application.employee.service.*;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.cache.EvictAllSalaryHistoryCaches;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.infrastructure.annotation.customannotation.serviceoperation.EmployeeWriteOperation;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.dto.employee.EmployeePrivateReadOnlyDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;


@Service
public class EmployeeService {
    private final EmployeeCreateService employeeCreateService;
    private final EmployeeDeleteService employeeDeleteService;
    private final EmployeeStatusService employeeStatusService;
    private final EmployeeUpdateService employeeUpdateService;
    private final EmployeeViewerService employeeViewerService;
    private final CurrentUserService currentUserService;

    public EmployeeService(EmployeeCreateService employeeCreateService,
                           EmployeeDeleteService employeeDeleteService,
                           EmployeeStatusService employeeStatusService,
                           EmployeeUpdateService employeeUpdateService,
                           EmployeeViewerService employeeViewerService,
                           CurrentUserService currentUserService) {
        this.employeeCreateService = employeeCreateService;
        this.employeeDeleteService = employeeDeleteService;
        this.employeeStatusService = employeeStatusService;
        this.employeeUpdateService = employeeUpdateService;
        this.employeeViewerService = employeeViewerService;
        this.currentUserService = currentUserService;
    }





    @Transactional(readOnly = true)
    @Cacheable(value = "employeeList",
            key = "#employeeViewerRequest.employeeFilterDTO +" +
                    " '-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize" +
                    " + '-' + #pageable.sort.toString() : 'UNPAGED')",
            sync = true)
    public Page<EmployeeInternalReadOnlyDTO> employeeViewer(final Pageable pageable,
                                                            final EmployeeViewerRequest employeeViewerRequest) {
        return employeeViewerService.employeeViewer(pageable,
                employeeViewerRequest.getEmployeeFilterDTO());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allEmployees",
            key = "#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<EmployeeInternalReadOnlyDTO> viewAllEmployee(final Pageable pageable) {

        return employeeViewerService.viewAllEmployee(pageable);
    }

    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<EmployeeInternalReadOnlyDTO> viewEmployeeById(final List<EmployeeIdRequest> employeeIdRequests) {
        Function<EmployeeIdRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeViewerService.viewEmployeeById(r.getEmployeeId());


        return StreamMapper.map(employeeIdRequests, f);
    }

    @Transactional(readOnly = true)
    public EmployeePrivateReadOnlyDTO viewCurrentLoggedEmployee() {
        return employeeViewerService.viewCurrentLoggedEmployee(
                currentUserService.getCurrentLoggedEmployeeId()
        );
    }

    @Transactional(readOnly = true)
    public EmployeePrivateReadOnlyDTO viewCurrentManagerOfLoggedEmployee() {
        return employeeViewerService.viewCurrentManagerOfLoggedEmployee(
                currentUserService.getCurrentLoggedEmployeeId()
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "descendingEmployees",
            key = "#employeeLeaderboardViewRequest.orderingAmount",
            sync = true)
    public Map<String, Map<String, Object>> viewEmployeeByTopSalary(final EmployeeLeaderboardViewRequest
                                                                                      employeeLeaderboardViewRequest) {
        return employeeViewerService.viewEmployeeByTopSalary(
                employeeLeaderboardViewRequest.getOrderingAmount()
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "ascendingEmployees",
            key = "#employeeLeaderboardViewRequest.orderingAmount",
            sync = true)
    public Map<String, Map<String, Object>> viewEmployeeByBottomSalary(final EmployeeLeaderboardViewRequest
                                                                            employeeLeaderboardViewRequest) {
        return employeeViewerService.viewEmployeeByBottomSalary(
                employeeLeaderboardViewRequest.getOrderingAmount()
        );
    }

    @EmployeeWriteOperation
    public List<EmployeeInternalReadOnlyDTO> createEmployee(final List<CreateEmployeeRequest>
                                                    createEmployeeRequests) {
        Function<CreateEmployeeRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeCreateService.createEmployee(r.getEmployeeCreateDTO());

        return StreamMapper.map(createEmployeeRequests, f);


    }

    @EmployeeWriteOperation
    public List<EmployeeInternalReadOnlyDTO> deleteEmployee(final List<EmployeeIdRequest>
                                                            employeeIdRequests) {
        Function<EmployeeIdRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeDeleteService.deleteEmployee(
                        r.getEmployeeId()
                );

        return StreamMapper.map(employeeIdRequests, f);
    }

    @EmployeeWriteOperation
    public List<EmployeeInternalReadOnlyDTO> terminateEmployee(final List<EmployeeIdRequest>
                                                            employeeIdRequests) {
        Function<EmployeeIdRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeStatusService.terminateEmployee(
                        r.getEmployeeId()
                );

        return StreamMapper.map(employeeIdRequests, f);
    }

    @EmployeeWriteOperation
    public List<EmployeeInternalReadOnlyDTO> unterminateEmployee(final List<EmployeeIdRequest>
                                                            employeeIdRequests) {
        Function<EmployeeIdRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeStatusService.unterminateEmployee(
                        r.getEmployeeId()
                );

        return StreamMapper.map(employeeIdRequests, f);
    }



    @EmployeeWriteOperation
    public List<Map<String, Object>> updateEmployeeRole(final List<UpdateEmployeeRoleRequest>
                                                                 updateEmployeeRoleRequests) {
        Function<UpdateEmployeeRoleRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeRole(
                        r.getEmployeeId(),
                        r.getRole()
                );

        return StreamMapper.map(updateEmployeeRoleRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> intentionalUpdateEmployeeHireDate(final List<IntentionalUpdateEmployeeHireDateRequest>
                                                                intentionalUpdateEmployeeHireDateRequests) {
        Function<IntentionalUpdateEmployeeHireDateRequest, Map<String, Object>> f = r ->
                employeeUpdateService.intentionalUpdateEmployeeHireDate(
                        r.getEmployeeId(),
                        r.getNewHireDate()
                );

        return StreamMapper.map(intentionalUpdateEmployeeHireDateRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> updateEmployeeManager(final List<UpdateEmployeeManagerRequest>
                                                                               updateEmployeeManagerRequests) {

        Function<UpdateEmployeeManagerRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeManager(
                        r.getEmployeeId(),
                        r.getManagerId()
                );
        return StreamMapper.map(updateEmployeeManagerRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> updateEmployeeDepartment(final List<UpdateEmployeeDepartmentRequest>
                                                                   updateEmployeeDepartmentRequests) {
        Function<UpdateEmployeeDepartmentRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeDepartment(
                        r.getEmployeeId(),
                        r.getDepartmentId()
                );
        return StreamMapper.map(updateEmployeeDepartmentRequests, f);

    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> unassignEmployeeManager(final List<EmployeeIdRequest>
                                                                     employeeIdRequests) {
        Function<EmployeeIdRequest, Map<String, Object>> f = r ->
                employeeUpdateService.unassignEmployeeManager(
                        r.getEmployeeId()
                );

        return StreamMapper.map(employeeIdRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> unassignEmployeeDepartment(final List<EmployeeIdRequest>
                                                                        employeeIdRequests) {
        Function<EmployeeIdRequest, Map<String, Object>> f = r ->
                employeeUpdateService.unassignEmployeeDepartment(
                        r.getEmployeeId()
                );

        return StreamMapper.map(employeeIdRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> updateEmployeeProfilePhotoUrl(final List<UpdateEmployeeProfilePhotoUrlRequest>
                                                                               updateEmployeeProfilePhotoUrlRequest) {
        Function<UpdateEmployeeProfilePhotoUrlRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeProfilePhotoUrl(
                        r.getEmployeeId(),
                        r.getNewProfileUrl()
                );

        return StreamMapper.map(updateEmployeeProfilePhotoUrlRequest, f);
    }

    @EmployeeWriteOperation
    @EvictAllSalaryHistoryCaches
    public List<Map<String, Object>> updateEmployeeSalary(final List<UpdateEmployeeSalaryRequest>
                                                                  updateEmployeeSalaryRequests) {
        Function<UpdateEmployeeSalaryRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeSalary(
                        r.getEmployeeId(),
                        r.getNewSalary(),
                        r.getOptionalNote()
                );

        return StreamMapper.map(updateEmployeeSalaryRequests, f);
    }

    @EmployeeWriteOperation
    public List<Map<String, Object>> updateEmployeeEmploymentStatus(final List<UpdateEmployeeEmploymentStatusRequest>
                                                                            updateEmployeeEmploymentStatusRequests) {
        Function<UpdateEmployeeEmploymentStatusRequest, Map<String, Object>> f = r ->
                employeeUpdateService.updateEmployeeEmploymentStatus(
                        r.getEmployeeId(),
                        r.getEmploymentStatus()
                );

        return StreamMapper.map(updateEmployeeEmploymentStatusRequests, f);
    }


    @EmployeeWriteOperation
    public EmployeePrivateReadOnlyDTO updateEmployeeInfo(final UpdateEmployeeInfoRequest
                                                                updateEmployeeInfoRequest) {
        return employeeUpdateService.updateEmployeeInfo(
                 updateEmployeeInfoRequest.getEmployeeCommonInfoUpdateDTO()
        );
    }

    @EmployeeWriteOperation
    public List<EmployeeInternalReadOnlyDTO> updateEmployeeInternalInfo(final List<UpdateEmployeeInternalInfoRequest>
                                                                        updateEmployeeInternalInfoRequests) {
        Function<UpdateEmployeeInternalInfoRequest, EmployeeInternalReadOnlyDTO> f = r ->
                employeeUpdateService.updateEmployeeInternalInfo(
                        r.getEmployeeId(),
                        r.getEmployeeInternalInfoUpdateDTO()
                );

        return StreamMapper.map(updateEmployeeInternalInfoRequests, f);
    }











}
