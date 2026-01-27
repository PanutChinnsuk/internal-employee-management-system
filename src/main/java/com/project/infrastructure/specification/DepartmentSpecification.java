package com.project.infrastructure.specification;

import com.project.core.enumlist.DepartmentStatus;
import com.project.infrastructure.model.Department;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class DepartmentSpecification {
    public Specification<Department> findByDepartmentName(final String departmentName) {
        return SpecificationHelper.like(departmentName, "departmentName");
    }

    public Specification<Department> findByDescription(final String description) {
        return SpecificationHelper.like(description, "description");
    }

    public Specification<Department> findByDepartmentStatus(final DepartmentStatus departmentStatus) {
        return SpecificationHelper.equal(departmentStatus, "departmentStatus");
    }


}
