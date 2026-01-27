package com.project.api.controller.department;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.request.department.DepartmentIdRequest;
import com.project.application.service.DepartmentService;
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
@RequestMapping("/departmentAdmin")
@PreAuthorize("hasRole('ADMIN')")
@Validated
public class DepartmentAdminController {
    private final DepartmentService departmentService;

    public DepartmentAdminController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/delete")
    public ResponseEntity<List<DepartmentReadOnlyDTO>> deleteDepartment(@RequestBody @NotEmptyList List<@Valid DepartmentIdRequest>
                                                                                departmentIdRequests) {
        return ResponseEntity.ok(departmentService.deleteDepartment(
                departmentIdRequests
        ));
    }
}
