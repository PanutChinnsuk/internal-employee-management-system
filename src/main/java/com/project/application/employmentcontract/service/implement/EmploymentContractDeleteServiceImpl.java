package com.project.application.employmentcontract.service.implement;

import com.project.application.employmentcontract.EmploymentContractManager;
import com.project.application.employmentcontract.service.EmploymentContractDeleteService;
import com.project.application.employmentcontract.service.util.EmploymentContractFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.api.dto.employmentcontract.EmploymentContractInternalReadOnlyDTO;
import com.project.core.enumlist.ContractStatus;
import com.project.core.exception.Forbidden;
import com.project.infrastructure.model.EmploymentContract;
import org.springframework.stereotype.Service;

@Service
public class EmploymentContractDeleteServiceImpl implements EmploymentContractDeleteService {
    private final EmploymentContractFinderService employmentContractFinderService;
    private final EmploymentContractManager employmentContractManager;

    public EmploymentContractDeleteServiceImpl(EmploymentContractFinderService employmentContractFinderService,
                                               EmploymentContractManager employmentContractManager) {
        this.employmentContractFinderService = employmentContractFinderService;
        this.employmentContractManager = employmentContractManager;


    }





    @Override
    @Audit(action = "DELETE_EMPLOYMENT_CONTRACT", targetTable = AuditLogTargetTables.EmploymentContract)
    public EmploymentContractInternalReadOnlyDTO intentionalDeleteEmploymentContract(@TargetAuditId final Long employmentContractId) {
       EmploymentContract employmentContract = employmentContractFinderService
               .quickGetEmploymentContract(employmentContractId);

       if (employmentContract.getContractStatus() != ContractStatus.TERMINATED) {
           throw new Forbidden("Failed to delete employment contract" +
                   " : Employment contract must have terminated status in order to be deleted.");
       }

       EmploymentContractInternalReadOnlyDTO dto = employmentContractManager.getDTO(employmentContract);

        employmentContractManager.deleteAndLog(employmentContract,
                "Deleted employment contract id of " + employmentContractId + ".",
                dto);
       return dto;
    }




}
