package com.project.api.dto.filter;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;
import java.util.Objects;

public class AuditLogFilterDTO {
    @PositiveOrZero
    private Long userAccountId;

    @NotBlankIfPresent
    private String action;

    @NotBlankIfPresent
    private String targetTable;

    @PositiveOrZero
    private Long targetId;

    private LocalDateTime timestampMin;
    private LocalDateTime timestampMax;


    public AuditLogFilterDTO() {
        super();
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public void setTargetTable(String targetTable) {
        this.targetTable = targetTable;
    }



    public void setAction(String action) {
        this.action = action;
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }

    public void setTimestampMax(LocalDateTime timestampMax) {
        this.timestampMax = timestampMax;
    }

    public void setTimestampMin(LocalDateTime timestampMin) {
        this.timestampMin = timestampMin;
    }

    public String getAction() {
        return action;
    }

    public String getTargetTable() {
        return targetTable;
    }

    public Long getTargetId() {
        return targetId;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public LocalDateTime getTimestampMax() {
        return timestampMax;
    }

    public LocalDateTime getTimestampMin() {
        return timestampMin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuditLogFilterDTO that = (AuditLogFilterDTO) o;
        return Objects.equals(userAccountId, that.userAccountId) &&
                Objects.equals(action, that.action) &&
                Objects.equals(targetTable, that.targetTable) &&
                Objects.equals(targetId, that.targetId) &&
                Objects.equals(timestampMin, that.timestampMin) &&
                Objects.equals(timestampMax, that.timestampMax);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                userAccountId,
                action,
                targetTable,
                targetId,
                timestampMin,
                timestampMax
        );
    }

}
