package com.project.application.employmentcontract.service.util;

import com.project.application.employee.service.util.EmployeeValidatorService;
import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import com.project.core.exception.Conflict;
import com.project.core.exception.Forbidden;
import com.project.core.exception.Invalidation;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.EmploymentContract;
import com.project.core.record.EmploymentContractCommonField;
import com.project.infrastructure.repository.EmploymentContractRepository;
import com.project.core.genericvalidation.EnumValidation;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EmploymentContractValidatorService {

    private final EmploymentContractRepository employmentContractRepository;
    private final EmployeeValidatorService employeeValidatorService;


    public EmploymentContractValidatorService(EmploymentContractRepository employmentContractRepository,
                                              EmployeeValidatorService employeeValidatorService) {

        this.employmentContractRepository = employmentContractRepository;
        this.employeeValidatorService = employeeValidatorService;


    }


    public void findConflicts(final EmploymentContractCommonField
                                                         employmentContractCommonField) {
        String fileUrl = employmentContractCommonField.fileUrl();

        List<EmploymentContract> conflict = employmentContractRepository.findConflicts(fileUrl);


        Map<String, Object> errorList = conflict.stream().filter(f
                -> f.getFileUrl().equals(fileUrl)).collect(Collectors.toMap(
                ec -> "Employment contract id " + ec.getContractId(),
                ec -> "Already have this url.",
                (a,b) -> a
        ));



        if (!errorList.isEmpty()) {
            throw new Conflict("file url already exist.", errorList);
        }


    }

    public void validateEmploymentContractEmployeeStatus(final EmploymentContract employmentContract) {
        Employee employee = employmentContract.getEmployee();
        employeeValidatorService.validateEmployeeStatus(employee);

    }


    public void validateEmploymentContractStatusIsTerminated(final EmploymentContract employmentContract) {
        if (employmentContract.getContractStatus() == ContractStatus.TERMINATED) {
            throw new Forbidden( "This employment contract is archived," +
                    " further action applied or by" +
                    " this employment contract is not allowed.");
        }
    }

    public void validateEmploymentContractStatusIsExpired(final EmploymentContract employmentContract) {
        if (employmentContract.getContractStatus() == ContractStatus.EXPIRED) {
            throw new Forbidden("This employment contract is already expired," +
                    " consider to reactivate the contract before taking any actions.");
        }
    }

    public void validateContractStatusEnum(final ContractStatus contractStatus) {
        if (!EnumValidation
                .isGlobalEnumValid(contractStatus, EnumValidation
                        .allowedContractStatus)) {
            throw new Invalidation("contract status is invalid.");
        }


    }

    public void validateContractTypeEnum(final ContractType contractType,
                                         final Employee employee) {
        if (!EnumValidation
                .isGlobalEnumValid(contractType, EnumValidation
                        .allowedContractType)) {
            throw new Invalidation("contract type is invalid.");
        }
        if (employee != null) {
            if (contractType == employee.getEmploymentType()) {
                Map<String, Object> errList = new HashMap<>();
                errList.put("ID" + employee.getEmployeeId(),
                        "Already have this contract type/employment type.");

                throw new Conflict("Employee already has this contract type/employment type.",
                        errList);
            }
        }

    }


}
