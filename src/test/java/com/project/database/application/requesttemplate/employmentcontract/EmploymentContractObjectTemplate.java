package com.project.database.application.requesttemplate.employmentcontract;

import com.project.api.dto.employmentcontract.EmploymentContractCreateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractForcedUpdateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractType;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class EmploymentContractObjectTemplate {
    private EmploymentContractObjectTemplate() {

    }

    public static final EmploymentContractCreateDTO getEmploymentContractCreateDTO() {
        EmploymentContractCreateDTO dto = new EmploymentContractCreateDTO();
        dto.setContractType(ContractType.INTERN);
        dto.setEmployeeId(21L);
        dto.setEndDate(LocalDate.now().plus(2, ChronoUnit.YEARS));
        dto.setFileUrl("assFileUrl.whateverAss");
        dto.setStartDate(LocalDate.now().plus(15, ChronoUnit.DAYS));


        return dto;
    }

    public static final EmploymentContractForcedUpdateDTO getEmploymentContractForcedUpdateDTO() {
        EmploymentContractForcedUpdateDTO dto = new EmploymentContractForcedUpdateDTO();
        dto.setEndDate(LocalDate.now().plus(15, ChronoUnit.DAYS));

        return dto;
    }

    public static final EmploymentContractInternalReadOnlyDTO getEmploymentContractInternalDTO() {
        return new EmploymentContractInternalReadOnlyDTO();
    }
}
