package com.project.api.dto.department;


import com.project.infrastructure.annotation.customannotation.constraintvalidator.NotBlankIfPresent;
import jakarta.validation.constraints.Size;


public class DepartmentUpdateDTO {



    @Size(min = 3, max = 100)
    @NotBlankIfPresent
    private String departmentName;



    @NotBlankIfPresent
    private String description;

    public DepartmentUpdateDTO() {
        super();
    }

    public String getDescription() {
        return description;
    }



    public String getDepartmentName() {
        return departmentName;
    }



    public void setDescription(String description) {
        this.description = description;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }


}
