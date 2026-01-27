package com.project.application.department.service.util;


import com.project.core.enumlist.DepartmentStatus;
import com.project.core.exception.Conflict;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.core.generichelper.GenericHelper;
import com.project.infrastructure.model.Department;
import com.project.core.record.DepartmentCommonField;
import com.project.infrastructure.repository.DepartmentRepository;
import com.project.core.genericvalidation.EnumValidation;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DepartmentValidatorService {
    private final DepartmentRepository departmentRepository;




    public DepartmentValidatorService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;


    }

    public void validateDepartmentStatus(final Department department) {
        if (department.getDepartmentStatus() == DepartmentStatus.ARCHIVED) {
           throw new Forbidden("Department is archived.");
        }
    }

    public void findConflicts(final DepartmentCommonField departmentCommonField) {
        String departmentName = departmentCommonField.departmentName();
        String departmentDescription = departmentCommonField.description();

        if (departmentName.equals(departmentDescription)) {
            throw new IllegalArgumentException("Department name cannot be the same as department description.");
        }

        List<Department> conflicts = departmentRepository.findConflicts(departmentName, departmentDescription);

        Map<String, Object> errorList = conflicts.stream().filter(
                d -> (GenericHelper.isStringMatched(departmentName, d.getDepartmentName())) ||
                        (GenericHelper.isStringMatched(departmentDescription, d.getDescription()))
        ).collect(Collectors.toMap(
                d -> "Department id " + d.getDepartmentId(),
                d -> {
                    List<String> conflictList = new ArrayList<>();
                    if (GenericHelper.isStringMatched(departmentName, d.getDepartmentName()))
                    {conflictList.add("Already have this department name.");}

                    if (GenericHelper.isStringMatched(departmentDescription, d.getDescription()))
                    {conflictList.add("Already have this department description.");}

                    return conflictList;
                },
                (a,b) -> a
        ));



        if (!errorList.isEmpty()) {
            throw new Conflict("Department name or department description already exist.", errorList);
        }
    }

    public void validateDepartmentStatusEnum(final DepartmentStatus departmentStatus,
                                         final Department department) {
        if (!EnumValidation
                .isGlobalEnumValid(departmentStatus, EnumValidation
                        .allowedDepartmentStatus)) {
            throw new Invalidation("department status is invalid.");
        }

        if (department != null) {
            if (department.getDepartmentStatus() == departmentStatus) {
                Map<String, Object> errList = new HashMap<>();

                errList.put("Department id " + department.getDepartmentId(),
                        "Already have this department status.");
                throw new Conflict("department already have this department status",
                        errList);
            }
        }



    }




}
