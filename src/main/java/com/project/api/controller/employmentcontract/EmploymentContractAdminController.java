package com.project.api.controller.employmentcontract;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.api.request.employmentcontract.EmploymentContractIdRequest;
import com.project.application.service.EmploymentContractService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employmentContractAdmin")
@PreAuthorize("hasRole('ADMIN')")
@Validated
public class EmploymentContractAdminController {
    private final EmploymentContractService employmentContractService;

    public EmploymentContractAdminController(EmploymentContractService employmentContractService) {
        this.employmentContractService = employmentContractService;
    }




    @PostMapping("/delete")
    public ResponseEntity<List<EmploymentContractInternalReadOnlyDTO>> intentionalDeleteEmploymentContract(@RequestBody @NotEmptyList List<@Valid EmploymentContractIdRequest>
                                                                                          employmentContractIdRequests) {
        return ResponseEntity
                .ok(employmentContractService
                        .intentionalDeleteEmploymentContract(employmentContractIdRequests));
    }


}
