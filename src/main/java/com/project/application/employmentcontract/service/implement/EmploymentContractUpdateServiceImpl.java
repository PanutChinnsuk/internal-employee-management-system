package com.project.application.employmentcontract.service.implement;

import com.project.core.AppUtils;
import com.project.application.employee.service.util.EmployeeFinderService;
import com.project.application.employmentcontract.EmploymentContractManager;
import com.project.application.employmentcontract.service.EmploymentContractUpdateService;
import com.project.application.employmentcontract.service.util.EmploymentContractFinderService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employmentcontract.EmploymentContractForcedUpdateDTO;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.core.enumlist.ContractType;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.EmploymentContract;
import com.project.core.record.EmploymentContractCommonField;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class EmploymentContractUpdateServiceImpl implements EmploymentContractUpdateService {
    private final AppUtils appUtils;
    private final EmployeeFinderService employeeFinderService;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmploymentContractFinderService employmentContractFinderService;
    private final EmploymentContractManager employmentContractManager;

    public EmploymentContractUpdateServiceImpl(AppUtils appUtils,
                                               EmployeeFinderService employeeFinderService,
                                               EmploymentContractValidatorService employmentContractValidatorService,
                                               EmploymentContractFinderService employmentContractFinderService,
                                               EmploymentContractManager employmentContractManager) {
        this.appUtils = appUtils;
        this.employeeFinderService = employeeFinderService;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employmentContractFinderService = employmentContractFinderService;
        this.employmentContractManager = employmentContractManager;

    }










    @Override
    @Audit(action = "FORCE_UPDATE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO forcedUpdateEmploymentContract(@TargetAuditId final Long employmentContractId,
                                                                                final EmploymentContractForcedUpdateDTO employmentContractForcedUpdateDTO) {
        EmploymentContract employmentContract = employmentContractFinderService.quickGetEmploymentContract(employmentContractId);
        employmentContractValidatorService.validateEmploymentContractStatusIsTerminated(employmentContract);

        employmentContractValidatorService.
                validateEmploymentContractEmployeeStatus(employmentContract);


        Long employeeId = employmentContractForcedUpdateDTO.getEmployeeId();
        ContractType contractType = employmentContractForcedUpdateDTO.getContractType();
        ContractStatus contractStatus = employmentContractForcedUpdateDTO.getContractStatus();
        String fileUrl = employmentContractForcedUpdateDTO.getFileUrl();
        LocalDate startDate = employmentContractForcedUpdateDTO.getStartDate();
        LocalDate endDate = employmentContractForcedUpdateDTO.getEndDate();
        Long uploadedBy = employmentContractForcedUpdateDTO.getUploadedBy();
        LocalDateTime uploadDate = employmentContractForcedUpdateDTO.getUploadDate();


        if (employeeId != null) {
            Employee newEmployee = employeeFinderService.getActiveEmployee(employeeId);
            employmentContract.changeEmployee(newEmployee);
        }

        if (contractType != null) {
            employmentContractValidatorService.validateContractTypeEnum(contractType,
                    null);
            employmentContract.changeContractType(contractType);
        }

        if (contractStatus != null) {
            employmentContractValidatorService.
                    validateContractStatusEnum(contractStatus);
            employmentContract.changeContractStatus(contractStatus);
        };

        if (fileUrl != null) {
            EmploymentContractCommonField employmentContractCommonField = new EmploymentContractCommonField(
                    fileUrl
            );
            employmentContractValidatorService.findConflicts(employmentContractCommonField);
            employmentContract.changeFileUrl(fileUrl);
        }

        LocalDate finalNewStartDate = appUtils.getEffectiveDate(startDate,
                employmentContract.getStartDate());

        LocalDate finalNewEndDate = appUtils.getEffectiveDate(endDate,
                employmentContract.getEndDate());

        RangeValidation.startDateNotAfterMaxDate(finalNewStartDate, finalNewEndDate);


        if (startDate != null) {employmentContract.changeStartDate(finalNewStartDate);};
        if (endDate != null) {employmentContract.changeEndDate(finalNewEndDate);};

        if (uploadedBy != null) {
            Employee newuploadedBy = employeeFinderService.getActiveEmployee(uploadedBy);
            employmentContract.changeUploadedBy(newuploadedBy);
        }

        if (uploadDate != null) {employmentContract.changeUploadDate(uploadDate);};

        return employmentContractManager.saveAndGetDTO(employmentContract,
                "Forced updated employment contract id of " +
                        employmentContractId + ".");
    }




}
