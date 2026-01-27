package com.project.api.controller.employmentcontract;

import com.project.api.request.employmentcontract.*;
import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.application.service.EmploymentContractService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employmentContractManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class EmploymentContractManagementController {
    private final EmploymentContractService employmentContractService;

    public EmploymentContractManagementController(EmploymentContractService employmentContractService) {
        this.employmentContractService = employmentContractService;
    }


    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<EmploymentContractInternalReadOnlyDTO>> employmentContractViewer(@PageableDefault Pageable pageable
            , @Valid @RequestBody EmploymentContractViewerRequest employmentContractViewerRequest) {
        return ResponseEntity
                .ok(employmentContractService.employmentContractViewer(pageable,
                        employmentContractViewerRequest));
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<EmploymentContractInternalReadOnlyDTO>> viewAllEmploymentContract(@PageableDefault Pageable pageable) {
        return ResponseEntity
                .ok(employmentContractService
                        .viewAllEmploymentContract(pageable));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> viewEmploymentContractById(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                          employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .viewEmploymentContractById(employmentContractIdRequests));
    }

    @PostMapping("/create")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> createEmploymentContract(@RequestBody @NotEmptyList List<@Valid CreateEmploymentContractRequest>
                                                                                                  createEmploymentContractRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .createEmploymentContract(createEmploymentContractRequests));
    }

    @PutMapping("/terminate")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> terminateEmploymentContract(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                                  employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .terminateEmploymentContract(employmentContractIdRequests));
    }

    @PutMapping("/unterminate")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> intentionalUnterminateEmploymentContract(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                                   employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .intentionalUnterminateEmploymentContract(employmentContractIdRequests));
    }

    @PutMapping("/reactivate")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> reactivateEmploymentContract(@RequestBody @NotEmptyList List<@Valid ReactivateEmploymentContractRequest>
                                                                                                                reactivateEmploymentContractRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .reactivateEmploymentContract(reactivateEmploymentContractRequests));
    }

    @PutMapping("/suspend")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> suspendEmploymentContract(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                                    employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .suspendEmploymentContract(employmentContractIdRequests));
    }

    @PutMapping("/unsuspend")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> unsuspendEmploymentContract(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                                 employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .unsuspendEmploymentContract(employmentContractIdRequests));
    }

    @PutMapping("/forceUpdate")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> forcedUpdateEmploymentContract(@RequestBody @NotEmptyList List<@Valid ForcedUpdateEmploymentContractRequest>
                                                                                              forcedUpdateEmploymentContractRequests) {
        return ResponseEntity.ok(employmentContractService
                .forcedUpdateEmploymentContract(forcedUpdateEmploymentContractRequests));
    }

}
