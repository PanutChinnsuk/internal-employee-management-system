package com.project.api.controller.employmentcontract;

import com.project.api.dto.employmentcontract.EmploymentContractPrivateReadOnlyDTO;
import com.project.application.service.EmploymentContractService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employmentContract")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
public class EmploymentContractController {
    private final EmploymentContractService employmentContractService;

    public EmploymentContractController(EmploymentContractService employmentContractService) {
        this.employmentContractService = employmentContractService;
    }


    @GetMapping("/myContracts")
    public ResponseEntity<Page<EmploymentContractPrivateReadOnlyDTO>> viewAllCurrentLoggedEmploymentContract(@PageableDefault Pageable pageable) {
        return ResponseEntity
                .ok(employmentContractService
                        .viewAllCurrentLoggedEmploymentContract(pageable));
    }

}
