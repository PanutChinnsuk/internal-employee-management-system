package com.project.infrastructure.specification;


import com.project.infrastructure.model.UserSession;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserSessionSpecification {
    public Specification<UserSession> findByUserAccountId(final Long userAccountId) {
        return SpecificationHelper.equal(userAccountId, "userAccount", "userId");
    }

    public Specification<UserSession> findByExpireRange(final LocalDateTime min,
                                                          final LocalDateTime max) {
        return SpecificationHelper.range(min, max, "expireAt");
    }





}
