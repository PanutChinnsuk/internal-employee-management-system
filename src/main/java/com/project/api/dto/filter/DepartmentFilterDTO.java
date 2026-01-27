package com.project.api.dto.filter;

import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import com.project.core.enumlist.DepartmentStatus;

import java.util.Objects;

public class DepartmentFilterDTO {
    @NotBlankIfPresent
    private String departmentName;

    @NotBlankIfPresent
    private String description;


    private DepartmentStatus departmentStatus;

    public DepartmentFilterDTO() {
        super();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setDepartmentStatus(DepartmentStatus departmentStatus) {
        this.departmentStatus = departmentStatus;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDescription() {
        return description;
    }

    public DepartmentStatus getDepartmentStatus() {
        return departmentStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DepartmentFilterDTO that = (DepartmentFilterDTO) o;
        return Objects.equals(departmentName, that.departmentName) &&
                Objects.equals(description, that.description) &&
                departmentStatus == that.departmentStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(departmentName, description, departmentStatus);
    }

}
