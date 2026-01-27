package com.project.application.employmentcontract.service.implement;

import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employmentcontract.EmploymentContractManager;
import com.project.application.employmentcontract.service.EmploymentContractCreateService;
import com.project.application.employmentcontract.service.util.EmploymentContractAuditService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.application.system.CurrentUserService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.api.dto.employmentcontract.EmploymentContractCreateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractType;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.EmploymentContract;
import com.project.core.record.EmploymentContractCommonField;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EmploymentContractCreateServiceImpl implements EmploymentContractCreateService {
    private final UserAccountFinderService userAccountFinderService;
    private final EmployeeFinderService employeeFinderService;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmploymentContractManager employmentContractManager;
    private final CurrentUserService currentUserService;
    private final EmploymentContractAuditService employmentContractAuditService;


    public EmploymentContractCreateServiceImpl(UserAccountFinderService userAccountFinderService,
                                               EmployeeFinderService employeeFinderService,
                                               EmploymentContractValidatorService employmentContractValidatorService,
                                               EmploymentContractManager employmentContractManager,
                                               CurrentUserService currentUserService,
                                               EmploymentContractAuditService employmentContractAuditService) {
        this.userAccountFinderService = userAccountFinderService;
        this.employeeFinderService = employeeFinderService;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employmentContractManager = employmentContractManager;
        this.currentUserService = currentUserService;
        this.employmentContractAuditService = employmentContractAuditService;


    }






    @Override
    public EmploymentContractInternalReadOnlyDTO createEmploymentContract(final EmploymentContractCreateDTO employmentContractCreateDTO) {
        Long employeeId = employmentContractCreateDTO.getEmployeeId();
        ContractType contractType = employmentContractCreateDTO.getContractType();
        String fileUrl = employmentContractCreateDTO.getFileUrl();
        LocalDate startDate = employmentContractCreateDTO.getStartDate();
        LocalDate endDate = employmentContractCreateDTO.getEndDate();



        employmentContractValidatorService.validateContractTypeEnum(contractType, null);

        RangeValidation.startDateNotAfterMaxDate(startDate, endDate);

        EmploymentContractCommonField employmentContractCommonField = new EmploymentContractCommonField(
                fileUrl
        );
        employmentContractValidatorService.findConflicts(employmentContractCommonField);

        Long currentUserId = currentUserService.getCurrentUserAccountId();

        Employee employee = employeeFinderService.getActiveEmployee(employeeId);
        Employee uploadedBy = userAccountFinderService.getActiveUserAccount(currentUserId)
                .getEmployee();


        EmploymentContract employmentContract = new EmploymentContract(
                employee,
                contractType,
                fileUrl,
                startDate,
                endDate,
                uploadedBy
        );

        EmploymentContractInternalReadOnlyDTO saved = employmentContractManager
                .saveAndGetDTO(employmentContract,
                        "Created employment contract.");

        employmentContractAuditService.logCreate(saved.getContractId());
        return saved;
    }








}
