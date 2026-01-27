package com.project.api.dto.auditlog;

import java.time.LocalDateTime;


public class AuditLogInternalReadOnlyDTO {

    private Long logId;


    private Long userId;

    private String employeeFullName;

    private String action;


    private String targetTable;



    private Long targetId;


    private LocalDateTime timestamp;

    public AuditLogInternalReadOnlyDTO() {
        super();
    }


    public String getEmployeeFullName() {
        return employeeFullName;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Long getLogId() {
        return logId;
    }

    public Long getTargetId() {
        return targetId;
    }

    public String getAction() {
        return action;
    }

    public String getTargetTable() {
        return targetTable;
    }

    public Long getUserId() {
        return userId;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setTargetTable(String targetTable) {
        this.targetTable = targetTable;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public void setEmployeeFullName(String employeeFullName) {
        this.employeeFullName = employeeFullName;
    }
}
