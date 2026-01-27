package com.project.infrastructure.model;

import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.core.ModelValidator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@DynamicUpdate
@Table(name = "employment_contracts")
public class EmploymentContract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    private Long contractId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;


    @NotNull
    @Column(name = "contract_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private ContractType contractType;

    @NotNull
    @Column(name = "contract_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ContractStatus contractStatus = ContractStatus.PENDING;

    @NotBlank
    @Column(name = "file_url", nullable = false, unique = true)
    private String fileUrl;

    @NotNull
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @NotNull
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uploaded_by", nullable = false)
    private Employee uploadedBy;

    @NotNull
    @Column(name = "upload_date", nullable = false)
    private LocalDateTime uploadDate = LocalDateTime.now();



    private void validateTerminated() {
        if (this.getContractStatus() == ContractStatus.TERMINATED) {
            throw new Forbidden("contract is terminated.");
        }
    }
    private void validateExpired() {
        if (this.contractStatus == ContractStatus.EXPIRED) {
            throw new Forbidden("contract is expired.");
        }

    }

    private void validateContractStartDateEndDate(LocalDate startDate, LocalDate endDate, Employee employee) {
        if (startDate.isAfter(endDate)) {
            throw new Invalidation("start date is after end date.");
        }
        if (startDate.isBefore(employee.getDateOfBirth())) {
            throw new Invalidation("start date is before employee date of birth.");
        }


    }

    private void validateUploadDate(LocalDateTime uploadDate) {
        if (uploadDate.toLocalDate().isBefore(this.uploadedBy.getDateOfBirth())) {
            throw new Invalidation("upload date is before uploaded by employee's date of birth.");
        }
    }


    protected EmploymentContract() {

    }

    public EmploymentContract(Employee employee,
                              ContractType contractType,
                              String fileUrl,
                              LocalDate startDate,
                              LocalDate endDate,
                              Employee uploadedBy) {
        ModelValidator.validateEmployeeFields(employee);
        validateContractStartDateEndDate(startDate, endDate, employee);
        ModelValidator.validateEmployeeFields(uploadedBy);

        this.employee = employee;
        this.contractType = contractType;
        this.fileUrl = fileUrl;
        this.startDate = startDate;
        this.endDate = endDate;
        this.uploadedBy = uploadedBy;


    }

    @PrePersist
    public void pendingCheck() {
       // System.out.println(this.startDate + " " + this.endDate + " " + this.employee);
        validateContractStartDateEndDate(this.startDate,this.endDate, this.employee);
        LocalDate now = LocalDateTime.now().toLocalDate();
        if (now.isAfter(startDate) || now.isEqual(startDate)) {
            contractStatus = ContractStatus.ACTIVE;
        }
    }

    public void changeEmployee(Employee employee) {
        validateTerminated();
        validateExpired();
        ModelValidator.validateEmployeeFields(employee);
        this.employee = employee;
    }
    public void changeContractType(ContractType contractType) {
        validateTerminated();
        validateExpired();
        this.contractType = contractType;
    }

    //NOT AFFECT BY BAD STATUS
    public void changeContractStatus(ContractStatus contractStatus) {

        this.contractStatus = contractStatus;
    }

    public void changeFileUrl(String fileUrl) {
        validateTerminated();
        validateExpired();
        this.fileUrl = fileUrl;
    }

    public void changeStartDate(LocalDate startDate) {
        validateTerminated();
        validateExpired();
        validateContractStartDateEndDate(startDate, this.endDate, this.employee);
        this.startDate = startDate;
    }

    public void changeEndDate(LocalDate endDate) {
        validateTerminated();
        validateExpired();
        validateContractStartDateEndDate(this.startDate, endDate, this.employee);
        this.endDate = endDate;
    }

    public void changeUploadedBy(Employee employee) {
        validateTerminated();
        validateExpired();
        ModelValidator.validateEmployeeFields(employee);
        this.uploadedBy = employee;
    }

    public void changeUploadDate(LocalDateTime uploadDate) {
        validateTerminated();
        validateExpired();
        validateUploadDate(uploadDate);
        this.uploadDate = uploadDate;
    }




    public Employee getEmployee() {
        return employee;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public ContractStatus getContractStatus() {
        return contractStatus;
    }

    public Employee getUploadedBy() {
        return uploadedBy;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public Long getContractId() {
        return contractId;
    }

    public String getFileUrl() {
        return fileUrl;
    }



}
