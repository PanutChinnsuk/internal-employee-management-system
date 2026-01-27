package com.project.api.controller.department;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotEmptyList;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.request.department.CreateDepartmentRequest;
import com.project.api.request.department.DepartmentIdRequest;
import com.project.api.request.department.UpdateDepartmentRequest;
import com.project.application.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departmentManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class DepartmentManagementController {
    private final DepartmentService departmentService;

    public DepartmentManagementController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping("/create")
    public ResponseEntity<List<DepartmentReadOnlyDTO>> createDepartment(@RequestBody @NotEmptyList List<@Valid CreateDepartmentRequest>
                                                                                   departmentRequests) {
        return ResponseEntity.ok(departmentService.createDepartment(
                departmentRequests
        ));
    }


    @PutMapping("/archive")
    public ResponseEntity<List<DepartmentReadOnlyDTO>> archiveDepartment(@RequestBody @NotEmptyList List<@Valid DepartmentIdRequest>
                                                                                departmentIdRequests) {
        return ResponseEntity.ok(departmentService.archiveDepartment(
                departmentIdRequests
        ));
    }

    @PutMapping("/unarchive")
    public ResponseEntity<List<DepartmentReadOnlyDTO>> unArchiveDepartment(@RequestBody @NotEmptyList List<@Valid DepartmentIdRequest>
                                                                                 departmentIdRequests) {
        return ResponseEntity.ok(departmentService.unArchiveDepartment(
                departmentIdRequests
        ));
    }

    @PutMapping("/update")
    public ResponseEntity<List<DepartmentReadOnlyDTO>> updateDepartment(@RequestBody @NotEmptyList List<@Valid UpdateDepartmentRequest>
                                                                                   updateDepartmentRequests) {
        return ResponseEntity.ok(departmentService.updateDepartment(
                updateDepartmentRequests
        ));
    }






}
