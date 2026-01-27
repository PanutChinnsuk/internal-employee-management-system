package com.project.application.service;

import com.project.api.request.employmentcontract.*;

import com.project.application.employmentcontract.service.*;
import com.project.application.system.CurrentUserService;
import com.project.infrastructure.StreamMapper;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.infrastructure.annotation.customannotation.serviceoperation.EmploymentContractWriteOperation;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Service
public class EmploymentContractService {
    private final EmploymentContractCreateService employmentContractCreateService;
    private final EmploymentContractDeleteService employmentContractDeleteService;
    private final EmploymentContractStatusService employmentContractStatusService;
    private final EmploymentContractUpdateService employmentContractUpdateService;
    private final EmploymentContractViewerService employmentContractViewerService;
    private final CurrentUserService currentUserService;

    public EmploymentContractService(EmploymentContractCreateService employmentContractCreateService,
                                     EmploymentContractDeleteService employmentContractDeleteService,
                                     EmploymentContractStatusService employmentContractStatusService,
                                     EmploymentContractUpdateService employmentContractUpdateService,
                                     EmploymentContractViewerService employmentContractViewerService,
                                     CurrentUserService currentUserService) {
        this.employmentContractCreateService = employmentContractCreateService;
        this.employmentContractDeleteService = employmentContractDeleteService;
        this.employmentContractStatusService = employmentContractStatusService;
        this.employmentContractUpdateService = employmentContractUpdateService;
        this.employmentContractViewerService = employmentContractViewerService;
        this.currentUserService = currentUserService;
    }



    @Transactional(readOnly = true)
    @Cacheable(value = "employmentContractList",
            key = "#employmentContractViewerRequest.employmentContractFilterDTO +" +
                    " '-' + (#pageable.isPaged() ? #pageable.pageNumber + '-' +" +
                    " #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED')",
            sync = true)
    public Page<EmploymentContractInternalReadOnlyDTO> employmentContractViewer(final Pageable pageable,
                                                                                final EmploymentContractViewerRequest
                                                                        employmentContractViewerRequest) {
        return employmentContractViewerService.employmentContractViewer(pageable,
                employmentContractViewerRequest.getEmploymentContractFilterDTO());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "allEmploymentContracts",
            key = "#pageable.isPaged() ? #pageable.pageNumber + '-' + #pageable.pageSize + '-' + #pageable.sort.toString() : 'UNPAGED'",
            sync = true)
    public Page<EmploymentContractInternalReadOnlyDTO> viewAllEmploymentContract(final Pageable pageable) {
        return employmentContractViewerService.viewAllEmploymentContract(pageable);
    }

    @Transactional(readOnly = true)
    public Page<EmploymentContractPrivateReadOnlyDTO> viewAllCurrentLoggedEmploymentContract(final Pageable pageable) {
        return employmentContractViewerService.
                viewAllCurrentLoggedEmploymentContract(pageable,
                        currentUserService.getCurrentLoggedEmployeeId());
    }

    @Transactional(readOnly = true)
    @BulkOperationLimit
    public List<EmploymentContractInternalReadOnlyDTO> viewEmploymentContractById(final List<EmploymentContractIdRequest>
                                                                                      employmentContractIdRequests) {
        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractViewerService.viewEmploymentContractById(r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> createEmploymentContract(final List<CreateEmploymentContractRequest>
                                                                                    createEmploymentContractRequests) {
        Function<CreateEmploymentContractRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractCreateService.createEmploymentContract(
                        r.getEmploymentContractCreateDTO());

        return StreamMapper.map(createEmploymentContractRequests, f);
    }


    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> intentionalDeleteEmploymentContract(final List<EmploymentContractIdRequest>
                                                                                   employmentContractIdRequests) {

        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractDeleteService.intentionalDeleteEmploymentContract(
                        r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }


    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> terminateEmploymentContract(final List<EmploymentContractIdRequest>
                                                                           employmentContractIdRequests) {
        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractStatusService.terminateEmploymentContract(
                        r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> intentionalUnterminateEmploymentContract(final List<EmploymentContractIdRequest>
                                                                                   employmentContractIdRequests) {
        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractStatusService.intentionalUnterminateEmploymentContract(
                        r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> reactivateEmploymentContract(final List<ReactivateEmploymentContractRequest>
                                                                                                reactivateEmploymentContractRequests) {
        Function<ReactivateEmploymentContractRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractStatusService.reactivateEmploymentContract(
                        r.getEmploymentContractId(),
                        r.getNewStartDate(),
                        r.getNewEndDate());

        return StreamMapper.map(reactivateEmploymentContractRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> suspendEmploymentContract(final List<EmploymentContractIdRequest>
                                                                                    employmentContractIdRequests) {
        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractStatusService.suspendEmploymentContract(
                        r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> unsuspendEmploymentContract(final List<EmploymentContractIdRequest>
                                                                                 employmentContractIdRequests) {

        Function<EmploymentContractIdRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractStatusService.unsuspendEmploymentContract(
                        r.getEmploymentContractId());

        return StreamMapper.map(employmentContractIdRequests, f);
    }

    @EmploymentContractWriteOperation
    public List<EmploymentContractInternalReadOnlyDTO> forcedUpdateEmploymentContract(final List<ForcedUpdateEmploymentContractRequest>
                                                                                   forcedUpdateEmploymentContractRequests) {
        Function<ForcedUpdateEmploymentContractRequest, EmploymentContractInternalReadOnlyDTO> f = r ->
                employmentContractUpdateService.forcedUpdateEmploymentContract(
                        r.getEmploymentContractId(),
                        r.getEmploymentContractForcedUpdateDTO());

        return StreamMapper.map(forcedUpdateEmploymentContractRequests, f);
    }

}
