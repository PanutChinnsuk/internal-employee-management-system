package com.project.api.controller.auditlog;


import com.project.api.dto.auditlog.AuditLogInternalReadOnlyDTO;
import com.project.api.request.auditlog.AuditLogIdRequest;
import com.project.api.request.auditlog.AuditLogViewerRequest;
import com.project.application.service.AuditLogService;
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
@RequestMapping("/auditLogManagement")
@PreAuthorize("hasAnyRole('ADMIN','HR')")
@Validated
public class AuditLogManagementController {
    private final AuditLogService auditLogService;

    public AuditLogManagementController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }


    @GetMapping("/viewAll")
    public ResponseEntity<Page<AuditLogInternalReadOnlyDTO>> viewAllAuditLog(@PageableDefault Pageable pageable) {
        return ResponseEntity.ok(auditLogService.viewAllAuditLog(pageable));
    }

    @PostMapping("/viewByFilter")
    public ResponseEntity<Page<AuditLogInternalReadOnlyDTO>> auditLogViewer(@PageableDefault Pageable pageable,
                                                                            @Valid @RequestBody AuditLogViewerRequest
                                                                     auditLogViewerRequest) {
        return ResponseEntity.ok(auditLogService.auditLogViewer(pageable,
                auditLogViewerRequest));
    }

    @PostMapping("/viewById")
    public ResponseEntity<List<AuditLogInternalReadOnlyDTO>> viewAuditLogByLogId(@RequestBody List<@Valid AuditLogIdRequest>
                                                                    auditLogIdRequests) {
        return ResponseEntity.ok(auditLogService.viewAuditLogByLogId(auditLogIdRequests));
    }
}
