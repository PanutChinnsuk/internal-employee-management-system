package com.project.api.dto.department;


import com.project.core.enumlist.DepartmentStatus;

public class DepartmentReadOnlyDTO {

    private Long departmentId;


    private String departmentName;

    private DepartmentStatus departmentStatus;

    private String description;

    public DepartmentReadOnlyDTO() {
        super();
    }

    public String getDescription() {
        return description;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public DepartmentStatus getDepartmentStatus() {
        return departmentStatus;
    }

    public String getDepartmentName() {
        return departmentName;
    }



    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDepartmentStatus(DepartmentStatus departmentStatus) {
        this.departmentStatus = departmentStatus;
    }
}
