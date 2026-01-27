package com.project.api.request.auditlog;

import com.project.api.dto.filter.AuditLogFilterDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class AuditLogViewerRequest {

    @Valid
    @NotNull
    private AuditLogFilterDTO auditLogFilterDTO;

    public AuditLogViewerRequest() {
        super();
    }

    public void setAuditLogFilterDTO(AuditLogFilterDTO auditLogFilterDTO) {
        this.auditLogFilterDTO = auditLogFilterDTO;
    }

    public AuditLogFilterDTO getAuditLogFilterDTO() {
        return auditLogFilterDTO;
    }
}
