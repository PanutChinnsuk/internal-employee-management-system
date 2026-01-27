package com.project.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;

@Entity
@Immutable
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long logId;


    @Column(name = "user_id", updatable = false)
    private Long userId;


    @NotBlank
    @Column(name = "action", nullable = false, updatable = false)
    private String action;

    @NotBlank
    @Size(min = 0, max = 40)
    @Column(name = "target_table", nullable = false, updatable = false)
    private String targetTable;


    @Column(name = "target_id", nullable = false, updatable = false)
    private Long targetId;

    @NotNull
    @Column(name = "timestamp", nullable = false, updatable = false)
    private LocalDateTime timestamp = LocalDateTime.now();







    protected AuditLog() {

    }

    public AuditLog(Long userId,
                    String action,
                    String targetTable,
                    Long targetId) {
        this.userId = userId;
        this.action = action;
        this.targetTable = targetTable;
        this.targetId = targetId;


    }



    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Fields are immutable.");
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
}
