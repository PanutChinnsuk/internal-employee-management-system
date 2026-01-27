package com.project.api.controller.salaryhistory;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.salaryhistory.SalaryHistoryInternalReadOnlyDTO;
import com.project.api.request.salaryhistory.SalaryHistoryIdRequest;
import com.project.api.request.salaryhistory.SalaryHistoryViewerRequest;
import com.project.application.service.SalaryHistoryService;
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
@RequestMapping("/salaryHistoryManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class SalaryHistoryManagementController {
    private final SalaryHistoryService salaryHistoryService;

    public SalaryHistoryManagementController(SalaryHistoryService salaryHistoryService) {
        this.salaryHistoryService = salaryHistoryService;
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<SalaryHistoryInternalReadOnlyDTO>> viewAllSalaryHistory(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(
                salaryHistoryService.viewAllSalaryHistory(pageable)
        );
    }

    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<SalaryHistoryInternalReadOnlyDTO>> salaryHistoryViewer(@PageableDefault Pageable pageable,
                                                                                      @Valid @RequestBody SalaryHistoryViewerRequest
                                                                              salaryHistoryViewerRequest) {
        return ResponseEntity.ok(
                salaryHistoryService.salaryHistoryViewer(pageable,
                        salaryHistoryViewerRequest)
        );
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<SalaryHistoryInternalReadOnlyDTO>> viewSalaryHistoryBySalaryHistoryId(@RequestBody @NotEmptyList List<@Valid SalaryHistoryIdRequest>
                                                                                      salaryHistoryIdRequests) {
        return ResponseEntity.ok(
                salaryHistoryService
                        .viewSalaryHistoryBySalaryHistoryId(salaryHistoryIdRequests)
        );
    }
}
