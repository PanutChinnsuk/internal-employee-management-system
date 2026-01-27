package com.project.application.service;

import com.project.application.department.service.*;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.infrastructure.annotation.customannotation.serviceoperation.DepartmentWriteOperation;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.request.department.CreateDepartmentRequest;
import com.project.api.request.department.DepartmentIdRequest;
import com.project.api.request.department.DepartmentViewerRequest;
import com.project.api.request.department.UpdateDepartmentRequest;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class DepartmentService {
    private final DepartmentCreateService departmentCreateService;
    private final DepartmentDeleteService departmentDeleteService;
    private final DepartmentStatusService departmentStatusService;
    private final DepartmentUpdateService departmentUpdateService;
    private final DepartmentViewerService departmentViewerService;
    private final CurrentUserService currentUserService;

    public DepartmentService(DepartmentCreateService departmentCreateService,
                             DepartmentDeleteService departmentDeleteService,
                             DepartmentStatusService departmentStatusService,
                             DepartmentUpdateService departmentUpdateService,
                             DepartmentViewerService departmentViewerService,
                             CurrentUserService currentUserService) {
        this.departmentCreateService = departmentCreateService;
        this.departmentDeleteService = departmentDeleteService;
        this.departmentStatusService = departmentStatusService;
        this.departmentUpdateService = departmentUpdateService;
        this.departmentViewerService = departmentViewerService;
        this.currentUserService = currentUserService;
    }



    @Transactional(readOnly = true)
    @Cacheable(value = "departmentList",
            key = "#departmentViewerRequest.departmentFilterDTO +" +
                    " '-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED')",
            sync = true)
    public Page<DepartmentReadOnlyDTO> departmentViewer(final Pageable pageable,
                                                        final DepartmentViewerRequest
                                                        departmentViewerRequest) {
        return departmentViewerService.departmentViewer(pageable,
                departmentViewerRequest.getDepartmentFilterDTO());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allDepartments",
            key = "#pageable.isPaged() ? #pageable.pageNumber +" +
                    " '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<DepartmentReadOnlyDTO> viewAllDepartment(final Pageable pageable) {
        return departmentViewerService.viewAllDepartment(pageable);
    }

    @Transactional(readOnly = true)
    @BulkOperationLimit
    public DepartmentReadOnlyDTO viewDepartmentById(final DepartmentIdRequest
                                                          departmentIdRequest) {
        return departmentViewerService.viewDepartmentById(departmentIdRequest.getDepartmentId());
    }

    @Transactional(readOnly = true)
    public DepartmentReadOnlyDTO viewCurrentLoggedDepartment() {
        return departmentViewerService.viewCurrentLoggedDepartment(
                currentUserService.getCurrentLoggedEmployeeId());
    }


    @DepartmentWriteOperation
    public List<DepartmentReadOnlyDTO> createDepartment(final List<CreateDepartmentRequest>
                                                        createDepartmentRequests) {
        Function<CreateDepartmentRequest, DepartmentReadOnlyDTO> f = r ->
                departmentCreateService
                        .createDepartment(r.getDepartmentCreateDTO());

        return StreamMapper.map(createDepartmentRequests, f);
    }

    @DepartmentWriteOperation
    public List<DepartmentReadOnlyDTO> deleteDepartment(final List<DepartmentIdRequest>
                                                                departmentIdRequests) {
        Function<DepartmentIdRequest, DepartmentReadOnlyDTO> f = r ->
                departmentDeleteService
                        .deleteDepartment(r.getDepartmentId());

        return StreamMapper.map(departmentIdRequests, f);
    }

    @DepartmentWriteOperation
    public List<DepartmentReadOnlyDTO> archiveDepartment(final List<DepartmentIdRequest>
                                                                departmentIdRequests) {
        Function<DepartmentIdRequest, DepartmentReadOnlyDTO> f = r ->
                departmentStatusService
                        .archiveDepartment(r.getDepartmentId());

        return StreamMapper.map(departmentIdRequests, f);
    }

    @DepartmentWriteOperation
    public List<DepartmentReadOnlyDTO> unArchiveDepartment(final List<DepartmentIdRequest>
                                                                departmentIdRequests) {
        Function<DepartmentIdRequest, DepartmentReadOnlyDTO> f = r ->
                departmentStatusService
                        .unArchiveDepartment(r.getDepartmentId());

        return StreamMapper.map(departmentIdRequests, f);
    }

    @DepartmentWriteOperation
    public List<DepartmentReadOnlyDTO> updateDepartment(final List<UpdateDepartmentRequest>
                                                        updateDepartmentRequests) {
        Function<UpdateDepartmentRequest, DepartmentReadOnlyDTO> f = r ->
                departmentUpdateService.updateDepartment(
                        r.getDepartmentId(),
                        r.getDepartmentUpdateDTO()
                );

        return StreamMapper.map(updateDepartmentRequests, f);
    }

}
