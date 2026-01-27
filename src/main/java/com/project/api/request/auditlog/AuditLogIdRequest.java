package com.project.api.request.auditlog;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class AuditLogIdRequest {
    @NotNull
    @PositiveOrZero
    private Long logId;

    public AuditLogIdRequest() {
        super();
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public Long getLogId() {
        return logId;
    }


}
