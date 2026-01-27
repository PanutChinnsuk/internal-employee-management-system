package com.project.api.dto.filter;

import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import jakarta.validation.constraints.PositiveOrZero;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class EmploymentContractFilterDTO {
    @PositiveOrZero
    private Long employeeId;

    private ContractType contractType;
    private ContractStatus contractStatus;

    private LocalDate startDateMin;
    private LocalDate startDateMax;

    private LocalDate endDateMin;
    private LocalDate endDateMax;

    @PositiveOrZero
    private Long uploadedBy;

    private LocalDateTime uploadDateMin;
    private LocalDateTime uploadDateMax;

    @PositiveOrZero
    private Integer expireWithin;

    private LocalDate expiredAt;


    public EmploymentContractFilterDTO() {
        super();
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setContractStatus(ContractStatus contractStatus) {
        this.contractStatus = contractStatus;
    }

    public void setContractType(ContractType contractType) {
        this.contractType = contractType;
    }

    public void setUploadedBy(Long uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public void setEndDateMax(LocalDate endDateMax) {
        this.endDateMax = endDateMax;
    }

    public void setEndDateMin(LocalDate endDateMin) {
        this.endDateMin = endDateMin;
    }

    public void setStartDateMax(LocalDate startDateMax) {
        this.startDateMax = startDateMax;
    }

    public void setStartDateMin(LocalDate startDateMin) {
        this.startDateMin = startDateMin;
    }

    public void setUploadDateMax(LocalDateTime uploadDateMax) {
        this.uploadDateMax = uploadDateMax;
    }

    public void setUploadDateMin(LocalDateTime uploadDateMin) {
        this.uploadDateMin = uploadDateMin;
    }

    public void setExpiredAt(LocalDate expiredAt) {
        this.expiredAt = expiredAt;
    }

    public void setExpireWithin(Integer expireWithin) {
        this.expireWithin = expireWithin;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public ContractStatus getContractStatus() {
        return contractStatus;
    }

    public Long getUploadedBy() {
        return uploadedBy;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public LocalDate getEndDateMax() {
        return endDateMax;
    }

    public LocalDate getEndDateMin() {
        return endDateMin;
    }

    public LocalDate getStartDateMax() {
        return startDateMax;
    }

    public LocalDate getStartDateMin() {
        return startDateMin;
    }

    public LocalDateTime getUploadDateMax() {
        return uploadDateMax;
    }

    public LocalDateTime getUploadDateMin() {
        return uploadDateMin;
    }

    public LocalDate getExpiredAt() {
        return expiredAt;
    }

    public Integer getExpireWithin() {
        return expireWithin;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmploymentContractFilterDTO that = (EmploymentContractFilterDTO) o;
        return Objects.equals(employeeId, that.employeeId) &&
                contractType == that.contractType &&
                contractStatus == that.contractStatus &&
                Objects.equals(startDateMin, that.startDateMin) &&
                Objects.equals(startDateMax, that.startDateMax) &&
                Objects.equals(endDateMin, that.endDateMin) &&
                Objects.equals(endDateMax, that.endDateMax) &&
                Objects.equals(uploadedBy, that.uploadedBy) &&
                Objects.equals(uploadDateMin, that.uploadDateMin) &&
                Objects.equals(uploadDateMax, that.uploadDateMax) &&
                Objects.equals(expireWithin, that.expireWithin) &&
                Objects.equals(expiredAt, that.expiredAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                employeeId,
                contractType,
                contractStatus,
                startDateMin,
                startDateMax,
                endDateMin,
                endDateMax,
                uploadedBy,
                uploadDateMin,
                uploadDateMax,
                expireWithin,
                expiredAt
        );
    }

}
