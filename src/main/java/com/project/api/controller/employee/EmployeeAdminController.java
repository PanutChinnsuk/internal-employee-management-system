package com.project.api.controller.employee;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.employee.EmployeeInternalReadOnlyDTO;
import com.project.api.request.employee.EmployeeIdRequest;
import com.project.application.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employeeAdmin")
@PreAuthorize("hasRole('ADMIN')")
@Validated
public class EmployeeAdminController {
    private final EmployeeService employeeService;

    public EmployeeAdminController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/delete")
    public ResponseEntity<List<EmployeeInternalReadOnlyDTO>> deleteEmployee(@RequestBody @NotEmptyList List<@Valid EmployeeIdRequest>
                                                                            employeeIdRequests) {
        return ResponseEntity.ok(employeeService.deleteEmployee(
                employeeIdRequests
        ));
    }


}


