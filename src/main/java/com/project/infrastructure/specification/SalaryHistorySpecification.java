package com.project.infrastructure.specification;

import com.project.infrastructure.model.SalaryHistory;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class SalaryHistorySpecification {

    public Specification<SalaryHistory> findByEmployeeId(final Long employeeId) {
        return SpecificationHelper.equal(employeeId, "employee", "employeeId");
    }

    public Specification<SalaryHistory> findByChangeByEmployeeId(final Long employeeId) {

        return SpecificationHelper.equal(employeeId, "changeBy", "employeeId");
    }

    public Specification<SalaryHistory> findByChangeDateRange(final LocalDateTime min,
                                                              final LocalDateTime max) {
        return SpecificationHelper.range(min, max, "changeDate");
    }

    public Specification<SalaryHistory> findByOldSalaryRange(final BigDecimal min,
                                                             final BigDecimal max) {

        return SpecificationHelper.range(min, max, "oldSalary");
    }

    public Specification<SalaryHistory> findByNewSalaryRange(final BigDecimal min,
                                                             final BigDecimal max) {

        return SpecificationHelper.range(min, max, "newSalary");
    }







}
