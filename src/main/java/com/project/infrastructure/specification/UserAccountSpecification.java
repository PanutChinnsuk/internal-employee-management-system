package com.project.infrastructure.specification;

import com.project.core.enumlist.AccessLevel;
import com.project.infrastructure.model.UserAccount;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class UserAccountSpecification {

    public Specification<UserAccount> findByAccessLevel(final AccessLevel accessLevel) {
        return SpecificationHelper.equal(accessLevel, "accessLevel");
    }

    public Specification<UserAccount> findByActiveStatus(final Boolean activeStatus) {
        return SpecificationHelper.equal(activeStatus, "isActive");
    }

    public Specification<UserAccount> findByEmployeeId(final Long employeeId) {

        return SpecificationHelper.equal(employeeId, "employee", "employeeId");
    }

    public Specification<UserAccount> findByUserName(final String userName) {

        return SpecificationHelper.like(userName, "userName");
    }





}
