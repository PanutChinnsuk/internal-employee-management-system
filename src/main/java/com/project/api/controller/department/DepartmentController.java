package com.project.api.controller.department;


import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.request.department.DepartmentIdRequest;
import com.project.api.request.department.DepartmentViewerRequest;
import com.project.application.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/department")
@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
@Validated
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }


    @GetMapping("/myDepartment")
    public ResponseEntity<DepartmentReadOnlyDTO> viewCurrentLoggedDepartment() {
        return ResponseEntity.ok(departmentService.viewCurrentLoggedDepartment());
    }

    @GetMapping("/viewAll")
    public ResponseEntity<Page<DepartmentReadOnlyDTO>> viewAllDepartment(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(departmentService.viewAllDepartment(pageable));
    }

    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<DepartmentReadOnlyDTO>> departmentViewer(@PageableDefault Pageable pageable,
                                                                         @Valid @RequestBody DepartmentViewerRequest
                                                                   departmentViewerRequest) {
        return ResponseEntity.ok(departmentService.departmentViewer(pageable,
                departmentViewerRequest));
    }

    @PostMapping("/viewById")
    public ResponseEntity<DepartmentReadOnlyDTO> viewDepartmentById(@PageableDefault Pageable pageable,
                                                                         @Valid @RequestBody DepartmentIdRequest
                                                                                 departmentIdRequest) {
        return ResponseEntity.ok(departmentService.viewDepartmentById(departmentIdRequest));
    }
}
