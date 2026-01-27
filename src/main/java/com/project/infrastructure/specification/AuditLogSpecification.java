package com.project.infrastructure.specification;

import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import com.project.infrastructure.model.AuditLog;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AuditLogSpecification {



    public Specification<AuditLog> findByUserAccountId(final Long userAccountId) {
        return SpecificationHelper.equal(userAccountId, "userAccount", "userId");
    }

    public Specification<AuditLog> findByAction(final String action) {
        return SpecificationHelper.like(action, "action");
    }

    public Specification<AuditLog> findByTargetTable(final String targetTable) {
        return SpecificationHelper.like(targetTable, "targetTable");
    }

    public Specification<AuditLog> findByTargetId(final Long targetId) {
       return SpecificationHelper.equal(targetId, "targetId");
    }

    public Specification<AuditLog> findByTimestampRange(final LocalDateTime min,
                                                        final LocalDateTime max) {
       return SpecificationHelper.range(min, max, "timestamp");
    }





}
