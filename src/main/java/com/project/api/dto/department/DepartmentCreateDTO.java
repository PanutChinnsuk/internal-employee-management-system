package com.project.api.dto.department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class DepartmentCreateDTO {



    @NotBlank
    @Size(min = 3, max = 100)
    private String departmentName;




    @NotBlank
    private String description;

    public DepartmentCreateDTO() {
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
