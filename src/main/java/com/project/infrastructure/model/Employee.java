package com.project.infrastructure.model;

import com.project.core.enumlist.*;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.core.ModelValidator;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@DynamicUpdate
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @NotBlank
    @Size(min = 3, max = 70)
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank
    @Size(min = 3, max = 70)
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotBlank
    @Email
    @Size(min = 3, max = 100)
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank
    @Size(min = 3, max = 20)
    @Column(name = "phone", nullable = false, unique = true)
    private String phone;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "address", nullable = false)
    private String address;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private Gender gender;

    @NotNull
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "national_id", nullable = false, unique = true)
    private String nationalId;


    @Size(min = 3, max = 100)
    @Column(name = "job_title")
    private String jobTitle;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type", nullable = false)
    private ContractType employmentType = ContractType.INTERN;


    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "employment_status", nullable = false)
    private EmploymentStatus employmentStatus = EmploymentStatus.ACTIVE;

    @NotNull
    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;


    @Column(name = "termination_date")
    private LocalDate terminationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee manager;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @NotNull
    @PositiveOrZero
    @Column(name = "salary", nullable = false)
    private BigDecimal salary = BigDecimal.ZERO;



    @Enumerated(EnumType.STRING)
    @Column(name = "salary_type")
    private SalaryType salaryType;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "bank_account_number", nullable = false, unique = true)
    private String bankAccountNumber;

    @NotBlank
    @Size(min = 3, max = 100)
    @Column(name = "tax_id_number", nullable = false, unique = true)
    private String taxIdNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role = Role.EMPLOYEE;

    @NotBlank
    @Column(name = "profile_photo_url", nullable = false, unique = true)
    private String profilePhotoUrl;

    @NotNull
    @Column(name = "registration_date", nullable = false)
    private LocalDateTime registrationDate = LocalDateTime.now();

    @Column(name = "updated_date")
    private LocalDateTime updatedDate = LocalDateTime.now();






    private void validateDOBandHireDate(LocalDate dateOfBirth, LocalDate hireDate) {
        if (dateOfBirth.isAfter(hireDate)) {
            throw new Invalidation("date of birth is after hire date.");
        }
        if (hireDate.isAfter(LocalDate.now())) {
            throw new Invalidation("hire date is in the future.");
        }

    }




    private void validateTerminationDate(LocalDate terminationDate) {
        if (terminationDate != null) {
            if (terminationDate.isBefore(this.hireDate)) {
                throw new Invalidation("termination date is before hire date.");
            }
            if (terminationDate.isBefore(this.dateOfBirth)) {
                throw new Invalidation("termination date is before date of birth.");
            }
            if (terminationDate.isAfter(LocalDate.now())) {
                throw new Invalidation("termination date is in the future.");
            }
        }


    }



    private void validateManager(Employee manager) {
         if (manager != null) {
             if (manager.getRole() != Role.MANAGER) {
                 throw new Forbidden("not a manager.");
             }
             if (manager.getEmploymentStatus() == EmploymentStatus.TERMINATED) {
                 throw new Forbidden("manager is terminated.");
             }
             if (manager.getEmployeeId().equals(this.employeeId)) {
                 throw new Forbidden("employee cannot have themselve as their own" +
                         " manager.");
             }

          }
    }

    private void validateDepartment(Department department) {
        if (department != null) {
            if (department.getDepartmentStatus() == DepartmentStatus.ARCHIVED) {
                throw new Forbidden("department is archived.");
            }
        }

    }


    private void validateRegistrationDate(LocalDateTime registrationDate) {
        LocalDate thisDate = registrationDate.toLocalDate();
        if (thisDate.isBefore(this.hireDate)) {
            throw new Invalidation("registration date is before hire date.");
        }
        if (thisDate.isBefore(this.dateOfBirth)) {
            throw new Invalidation("registration date is before date of birth.");
        }
    }

    private void validateSalary(BigDecimal anySalary) {
        if (this.salary.compareTo(anySalary) == 0) {
            throw new Invalidation("already have this salary.");
        }
    }


    protected Employee() {

    }

    public Employee(Builder builder) {

        validateDOBandHireDate(builder.dateOfBirth, builder.hireDate);
        validateManager(builder.manager);
        validateDepartment(builder.department);

        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.phone = builder.phone;
        this.address = builder.address;
        this.gender = builder.gender;
        this.dateOfBirth = builder.dateOfBirth;
        this.nationalId = builder.nationalId;
        this.jobTitle = builder.jobTitle;
        this.employmentType = builder.employmentType;
        this.hireDate = builder.hireDate;
        this.manager = builder.manager;
        this.department = builder.department;
        this.salary = builder.salary;
        this.salaryType = builder.salaryType;
        this.bankAccountNumber = builder.bankAccountNumber;
        this.taxIdNumber = builder.taxIdNumber;
        this.profilePhotoUrl = builder.profilePhotoUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String address;
        private Gender gender;
        private LocalDate dateOfBirth;
        private String nationalId;
        private String jobTitle;
        private ContractType employmentType;
        private LocalDate hireDate;
        private Employee manager;
        private Department department;
        private BigDecimal salary;
        private SalaryType salaryType;
        private String bankAccountNumber;
        private String taxIdNumber;
        private String profilePhotoUrl;

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder gender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Builder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder nationalId(String nationalId) {
            this.nationalId = nationalId;
            return this;
        }

        public Builder jobTitle(String jobTitle) {
            this.jobTitle = jobTitle;
            return this;
        }

        public Builder employmentType(ContractType employmentType) {
            this.employmentType = employmentType;
            return this;
        }

        public Builder hireDate(LocalDate hireDate) {
            this.hireDate = hireDate;
            return this;
        }

        public Builder manager(Employee manager) {
            this.manager = manager;
            return this;
        }

        public Builder department(Department department) {
            this.department = department;
            return this;
        }

        public Builder salary(BigDecimal salary) {
            this.salary = salary;
            return this;
        }

        public Builder salaryType(SalaryType salaryType) {
            this.salaryType = salaryType;
            return this;
        }

        public Builder bankAccountNumber(String bankAccountNumber) {
            this.bankAccountNumber = bankAccountNumber;
            return this;
        }

        public Builder taxIdNumber(String taxIdNumber) {
            this.taxIdNumber = taxIdNumber;
            return this;
        }

        public Builder profilePhotoUrl(String profilePhotoUrl) {
            this.profilePhotoUrl = profilePhotoUrl;
            return this;
        }

        public Employee build() {
            return new Employee(this
            );
        }
    }




    @PreUpdate
    private void preUpdate() {
        this.updatedDate = LocalDateTime.now();
    }

    public void changeFirstName(String firstName) {
        ModelValidator.validateEmployeeFields(this);
        this.firstName = firstName;
    }

    public void changeLastName(String lastName) {
        ModelValidator.validateEmployeeFields(this);
        this.lastName = lastName;
    }

    public void changeEmail(String email) {
        ModelValidator.validateEmployeeFields(this);
        this.email = email;
    }

    public void changePhone(String phone) {
        ModelValidator.validateEmployeeFields(this);
        this.phone = phone;
    }

    public void changeAddress(String address) {
        ModelValidator.validateEmployeeFields(this);
        this.address = address;
    }

    public void changeGender(Gender gender) {
        ModelValidator.validateEmployeeFields(this);
        this.gender = gender;
    }

    public void changeDateOfBirth(LocalDate dateOfBirth) {
        ModelValidator.validateEmployeeFields(this);
        validateDOBandHireDate(dateOfBirth, this.hireDate);
        this.dateOfBirth = dateOfBirth;
    }

    public void changeNationalId(String nationalId) {
        ModelValidator.validateEmployeeFields(this);
        this.nationalId = nationalId;
    }

    public void changeJobTitle(String jobTitle) {
        ModelValidator.validateEmployeeFields(this);
        this.jobTitle = jobTitle;
    }

    public void changeEmploymentType(ContractType employmentType) {
        ModelValidator.validateEmployeeFields(this);
        this.employmentType = employmentType;
    }

    //DOES NOT AFFECT BY TERMINATED STATUS
    public void changeEmploymentStatus(EmploymentStatus employmentStatus) {
       this.employmentStatus = employmentStatus;
    }

    //CAN BE NULL
    public void changeTerminationDate(LocalDate terminationDate) {
        validateTerminationDate(terminationDate);
        this.terminationDate = terminationDate;
    }

    public void changeHireDate(LocalDate hireDate) {
        ModelValidator.validateEmployeeFields(this);
        validateDOBandHireDate(this.dateOfBirth, hireDate);
        this.hireDate = hireDate;
    }



    public void changeManager(Employee manager) {

        ModelValidator.validateEmployeeFields(this);
        validateManager(manager);
        this.manager = manager;
    }

    public void changeDepartment(Department department) {
        ModelValidator.validateEmployeeFields(this);
        validateDepartment(department);
        this.department = department;
    }

    public void changeSalary(BigDecimal salary) {
        ModelValidator.validateEmployeeFields(this);
        validateSalary(salary);
        this.salary = salary;
    }

    public void changeSalaryType(SalaryType salaryType) {
        ModelValidator.validateEmployeeFields(this);
        this.salaryType = salaryType;
    }

    public void changeBankAccountNumber(String bankAccountNumber) {
        ModelValidator.validateEmployeeFields(this);
        this.bankAccountNumber = bankAccountNumber;
    }

    public void changeTaxIdNumber(String taxIdNumber) {
        ModelValidator.validateEmployeeFields(this);
        this.taxIdNumber = taxIdNumber;
    }

    public void changeRole(Role role) {
        ModelValidator.validateEmployeeFields(this);
        this.role = role;
    }

    public void changeProfilePhotoUrl(String profilePhotoUrl) {
        ModelValidator.validateEmployeeFields(this);
        this.profilePhotoUrl = profilePhotoUrl;
    }

    public void changeRegistrationDate(LocalDateTime registrationDate) {
        ModelValidator.validateEmployeeFields(this);
        validateRegistrationDate(registrationDate);
        this.registrationDate = registrationDate;
    }


    public Role getRole() {
        return role;
    }

    public ContractType getEmploymentType() {
        return employmentType;
    }

    public Department getDepartment() {
        return department;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public Employee getManager() {
        return manager;
    }

    public EmploymentStatus getEmploymentStatus() {
        return employmentStatus;
    }

    public Gender getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public SalaryType getSalaryType() {
        return salaryType;
    }

    public String getAddress() {
        return address;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getPhone() {
        return phone;
    }

    public String getProfilePhotoUrl() {
        return profilePhotoUrl;
    }

    public String getTaxIdNumber() {
        return taxIdNumber;
    }


}
