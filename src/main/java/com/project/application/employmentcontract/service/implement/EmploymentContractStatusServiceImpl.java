package com.project.application.employmentcontract.service.implement;

import com.project.core.AppUtils;
import com.project.application.employmentcontract.EmploymentContractManager;
import com.project.application.employmentcontract.service.EmploymentContractStatusService;
import com.project.application.employmentcontract.service.util.EmploymentContractFinderService;
import com.project.application.employmentcontract.service.util.EmploymentContractValidatorService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.EmploymentContract;
import com.project.core.genericvalidation.RangeValidation;
import org.springframework.stereotype.Service;



import java.time.LocalDate;
import java.util.List;

@Service
public class EmploymentContractStatusServiceImpl implements EmploymentContractStatusService {

    private final AppUtils appUtils;
    private final EmploymentContractValidatorService employmentContractValidatorService;
    private final EmploymentContractFinderService employmentContractFinderService;
    private final EmploymentContractManager employmentContractManager;

    public EmploymentContractStatusServiceImpl(AppUtils appUtils,
                                               EmploymentContractValidatorService employmentContractValidatorService,
                                               EmploymentContractFinderService employmentContractFinderService,
                                               EmploymentContractManager employmentContractManager) {
        this.appUtils = appUtils;
        this.employmentContractValidatorService = employmentContractValidatorService;
        this.employmentContractFinderService = employmentContractFinderService;
        this.employmentContractManager = employmentContractManager;

    }







    @Override
    @Audit(action = "TERMINATE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO terminateEmploymentContract(@TargetAuditId final Long employmentContractId) {
        ContractStatus terminatedStatus = ContractStatus.TERMINATED;

        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);
        if (employmentContract.getContractStatus() == terminatedStatus) {
            throw new Forbidden("Failed to terminate employment contract" +
                    " : This employment contract is already terminated.");
        }

        String logMessage = "Terminated contract id " + employmentContractId;


        return employmentContractManager.executeEmploymentContractUpdate(employmentContract,
                logMessage,
                List.of(ec -> ec.changeContractStatus(terminatedStatus)));
    }


    @Override
    @Audit(action = "UNTERMINATE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO intentionalUnterminateEmploymentContract(@TargetAuditId final Long employmentContractId) {
        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);
        if (employmentContract.getContractStatus() != ContractStatus.TERMINATED) {
            throw new Forbidden("Failed to unterminate employment contract" +
                    " : This employment contract is not terminated.");
        }
        employmentContractValidatorService.
                validateEmploymentContractEmployeeStatus(employmentContract);

        ContractStatus thisStatus = employmentContractManager.getContractStatusAccordingly(
                employmentContract.getStartDate(),
                employmentContract.getEndDate());

        String logMessage = "Unterminated contract id " + employmentContractId;

        return employmentContractManager.executeEmploymentContractUpdate(employmentContract,
                logMessage,
                List.of(ec -> ec.changeContractStatus(thisStatus)));
    }

    @Override
    @Audit(action = "REACTIVATE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO reactivateEmploymentContract(@TargetAuditId final Long employmentContractId,
                                                                              final LocalDate newStartDate,
                                                                              final LocalDate newEndDate) {
        RangeValidation.startDateNotAfterMaxDate(newStartDate, newEndDate);

        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);
        employmentContractValidatorService.
                validateEmploymentContractStatusIsTerminated(employmentContract);
        if (employmentContract.getContractStatus() != ContractStatus.EXPIRED) {
            throw new Forbidden("Failed to reactivate employment contract" +
                    " : This employment contract is not expired.");
        }
        employmentContractValidatorService.
                validateEmploymentContractEmployeeStatus(employmentContract);


        LocalDate finalNewStartDate = appUtils.getEffectiveDate(newStartDate,
                employmentContract.getStartDate());

        LocalDate finalNewEndDate = appUtils.getEffectiveDate(newEndDate,
                employmentContract.getEndDate());

        if (finalNewEndDate.isBefore(LocalDate.now())) {
            throw new Forbidden("Failed to reactivate employment contract" +
                    " : New end date must be after present time in order" +
                    " to be reactivate.");
        }

        ContractStatus thisStatus = employmentContractManager.getContractStatusAccordingly(
                finalNewStartDate,
                finalNewEndDate);

        String logMessage = "Reactivated contract id " + employmentContractId;

        return employmentContractManager.executeEmploymentContractUpdate(employmentContract,
                logMessage,
                List.of(ec -> ec.changeContractStatus(thisStatus)
                        ,ec -> ec.changeStartDate(finalNewStartDate),
                        ec -> ec.changeEndDate(finalNewEndDate)));
    }

    @Override
    @Audit(action = "SUSPEND_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO suspendEmploymentContract(@TargetAuditId final Long employmentContractId) {
        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);
        employmentContractValidatorService.
                validateEmploymentContractStatusIsTerminated(employmentContract);
        employmentContractValidatorService.
                validateEmploymentContractStatusIsExpired(employmentContract);

        ContractStatus thisStatus = ContractStatus.SUSPENDED;

        if (employmentContract.getContractStatus() == thisStatus) {
            throw new Forbidden("Failed to suspend employment contract" +
                    " : This employment contract is already suspended.");
        }
        employmentContractValidatorService.
                validateEmploymentContractEmployeeStatus(employmentContract);

        String logMessage = "Suspended contract Id " + employmentContractId + ".";


        return employmentContractManager.executeEmploymentContractUpdate(employmentContract,
                logMessage,
                List.of(ec -> ec.changeContractStatus(thisStatus)));
    }


    @Override
    @Audit(action = "UNSUSPEND_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO unsuspendEmploymentContract(@TargetAuditId final Long employmentContractId) {
        EmploymentContract employmentContract = employmentContractFinderService.
                quickGetEmploymentContract(employmentContractId);
        employmentContractValidatorService.
                validateEmploymentContractStatusIsTerminated(employmentContract);
        employmentContractValidatorService.
                validateEmploymentContractStatusIsExpired(employmentContract);
        if (employmentContract.getContractStatus() != ContractStatus.SUSPENDED) {
            throw new Forbidden("Failed to unsuspend employment contract" +
                    " : This employment contract is not suspended.");
        }
        employmentContractValidatorService.
                validateEmploymentContractEmployeeStatus(employmentContract);

        LocalDate startDate = employmentContract.getStartDate();
        LocalDate endDate = employmentContract.getEndDate();

        ContractStatus thisStatus = employmentContractManager.getContractStatusAccordingly(
                startDate,
                endDate);

        String logMessage = "Unsuspended contract id " + employmentContractId;

        return employmentContractManager.executeEmploymentContractUpdate(employmentContract,
                logMessage,
                List.of(ec -> ec.changeContractStatus(thisStatus),
                        ec -> ec.changeStartDate(startDate),
                        ec -> ec.changeEndDate(endDate)));
    }



}
