package com.project.api.controller.salaryhistory;


import com.project.api.dto.salaryhistory.SalaryHistoryPrivateReadOnlyDTO;
import com.project.application.service.SalaryHistoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salaryHistory")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
public class SalaryHistoryController {
    private final SalaryHistoryService salaryHistoryService;

    public SalaryHistoryController(SalaryHistoryService salaryHistoryService) {
        this.salaryHistoryService = salaryHistoryService;
    }

    @GetMapping("/myHistory")
    public ResponseEntity<Page<SalaryHistoryPrivateReadOnlyDTO>> viewAllCurrentLoggedSalaryHistory(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(salaryHistoryService
                .viewAllCurrentLoggedSalaryHistory(pageable));
    }
}
