package com.project.database.application.requesttemplate.department;


import com.project.api.dto.department.DepartmentCreateDTO;
import com.project.api.dto.department.DepartmentReadOnlyDTO;
import com.project.api.dto.department.DepartmentUpdateDTO;

public final class DepartmentObjectTemplate {
    private DepartmentObjectTemplate() {

    }

    public static final DepartmentCreateDTO getDepartmentCreateDTO(String dName,
                                                                   String dDes) {
        DepartmentCreateDTO dto = new DepartmentCreateDTO();
        dto.setDepartmentName(dName);
        dto.setDescription(dDes);


        return dto;
    }

    public static final DepartmentUpdateDTO getDepartmentUpdateDTO(String udName,
                                                                   String udDes) {
        DepartmentUpdateDTO dto = new DepartmentUpdateDTO();
        dto.setDepartmentName(udName);
        dto.setDescription(udDes);


        return dto;
    }


    public static final DepartmentReadOnlyDTO getDepartmentDTO() {
        return new DepartmentReadOnlyDTO();
    }

}

