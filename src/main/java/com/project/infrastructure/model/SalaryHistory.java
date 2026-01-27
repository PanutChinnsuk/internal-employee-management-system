package com.project.infrastructure.model;

import com.project.core.exception.Invalidation;
import com.project.core.ModelValidator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Immutable
@Table(name = "salary_history")
public class SalaryHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "salary_id")
    private Long salaryId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false, updatable = false)
    private Employee employee;

    @NotNull
    @Column(name = "old_salary", nullable = false, updatable = false)
    private BigDecimal oldSalary;

    @NotNull
    @Column(name = "new_salary", nullable = false, updatable = false)
    private BigDecimal newSalary;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by", nullable = false, updatable = false)
    private Employee changeBy;

    @NotNull
    @Column(name = "change_date", nullable = false, updatable = false)
    private final LocalDateTime changeDate = LocalDateTime.now();

    @Column(name = "note", updatable = false)
    private String note;

    private void validateOldSalaryNewSalary(BigDecimal oldSalary, BigDecimal newSalary) {
        if (oldSalary.compareTo(newSalary) == 0) {
            throw new Invalidation("old salary is the same as new salary.");
        }
    }

    protected SalaryHistory() {

    }

    public SalaryHistory(Employee employee,
                         BigDecimal oldSalary,
                         BigDecimal newSalary,
                         Employee changeBy,
                         String note) {
        ModelValidator.validateEmployeeFields(employee);
        validateOldSalaryNewSalary(oldSalary, newSalary);
        ModelValidator.validateEmployeeFields(changeBy);

        this.employee = employee;
        this.oldSalary = oldSalary;
        this.newSalary = newSalary;
        this.changeBy = changeBy;
        this.note = note;

    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Fields are immutable.");
    }




    public Employee getEmployee() {
        return employee;
    }

    public String getNote() {
        return note;
    }

    public BigDecimal getNewSalary() {
        return newSalary;
    }

    public BigDecimal getOldSalary() {
        return oldSalary;
    }

    public Employee getChangeBy() {
        return changeBy;
    }

    public LocalDateTime getChangeDate() {
        return changeDate;
    }

    public Long getSalaryId() {
        return salaryId;
    }


}
