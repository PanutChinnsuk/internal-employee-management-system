package com.project.infrastructure.model;

import com.project.core.enumlist.DepartmentStatus;
import com.project.core.exception.Forbidden;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate
@Table(name = "departments")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long departmentId;

    @NotBlank
    @Column(name = "department_name", nullable = false)
    @Size(min = 3, max = 100)
    private String departmentName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "department_status", nullable = false)
    private DepartmentStatus departmentStatus = DepartmentStatus.ACTIVE;

    @NotBlank
    @Column(name = "description", nullable = false)
    private String description;



    private void validateDepartmentStatus() {
        if (this.departmentStatus == DepartmentStatus.ARCHIVED) {
            throw new Forbidden("department is archived.");
        }
    }

    protected Department() {

    }

    public Department(String departmentName,
                      String description) {

        this.departmentName = departmentName;
        this.description = description;


    };

    public void changeDepartmentName(String departmentName) {
        validateDepartmentStatus();
        this.departmentName = departmentName;
    }

    public void changeDepartmentStatus(DepartmentStatus departmentStatus) {
        this.departmentStatus = departmentStatus;
    }

    public void changeDescription(String description) {
        validateDepartmentStatus();
        this.description = description;
    }




    public DepartmentStatus getDepartmentStatus() {
        return departmentStatus;
    }

    public String getDescription() {
        return description;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
