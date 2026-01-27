package com.project.infrastructure.specification;

import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import com.project.infrastructure.model.EmploymentContract;
import com.project.infrastructure.specification.specificationhelper.SpecificationHelper;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
public class EmploymentContractSpecification {

    public Specification<EmploymentContract> findByContractStatus(final ContractStatus contractStatus) {

        return SpecificationHelper.equal(contractStatus, "contractStatus");
    }

    public Specification<EmploymentContract> findByContractType(final ContractType contractType) {

        return SpecificationHelper.equal(contractType, "contractType");
    }



    public Specification<EmploymentContract> findByUploadDateRange(final LocalDateTime min,
                                                                   final LocalDateTime max) {

        return SpecificationHelper.range(min, max, "uploadDate");
    }

    public Specification<EmploymentContract> findExpiring(final Integer daysBefore,
                                                          final LocalDate dateAt) {
        if (daysBefore == null || dateAt == null) {
            return null;
        }

        return SpecificationHelper.range(dateAt.minus(daysBefore, ChronoUnit.DAYS),
                dateAt,
                "endDate");
    }

    public Specification<EmploymentContract> findByEmployeeId(final Long employeeId) {
        return SpecificationHelper.equal(employeeId, "employee", "employeeId");
    }

    public Specification<EmploymentContract> findUploadByByEmployeeId(final Long employeeId) {

        return SpecificationHelper.equal(employeeId, "uploadedBy", "employeeId");
    }



    public Specification<EmploymentContract> findByStartDateRange(final LocalDate min,
                                                                  final LocalDate max) {

        return SpecificationHelper.range(min, max, "startDate");
    }

    public Specification<EmploymentContract> findByEndDateRange(final LocalDate min,
                                                                final LocalDate max) {

        return SpecificationHelper.range(min, max, "endDate");
    }


}
