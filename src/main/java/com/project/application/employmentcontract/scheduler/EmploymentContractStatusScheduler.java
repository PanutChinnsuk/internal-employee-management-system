package com.project.application.employmentcontract.scheduler;


import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.core.enumlist.ContractStatus;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.repository.EmploymentContractRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class EmploymentContractStatusScheduler {
    private final EmploymentContractRepository employmentContractRepository;
    private final GlobalLogger globalLogger;


    public EmploymentContractStatusScheduler(EmploymentContractRepository employmentContractRepository,
                                             GlobalLogger globalLogger) {
        this.employmentContractRepository = employmentContractRepository;
        this.globalLogger = globalLogger;
    }




    @Scheduled(fixedDelay = 60 * 60 * 1000)
    @Audit(action = "AUTO_ACTIVE_ALL_STARTED_CONTRACTS", targetTable = AuditLogTargetTables.EmploymentContract)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void autoActiveAllPendingContracts() {
        employmentContractRepository.activeReachedPendingContracts(ContractStatus.ACTIVE,
                LocalDate.now(), ContractStatus.PENDING);
        globalLogger.transactionLog(
                "Active pending employment contracts.",
                "Failed to active pending employment contracts.."
        );
    }

    @Scheduled(fixedDelay = 60 * 60 * 1000)
    @Audit(action = "AUTO_EXPIRE_ALL_ENDED_CONTRACTS", targetTable = AuditLogTargetTables.EmploymentContract)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void autoExpireAllEndedContracts() {
        employmentContractRepository.expireEndedContracts(ContractStatus.EXPIRED,
                LocalDate.now(), ContractStatus.ACTIVE);
        globalLogger.transactionLog(
                "Expired ended employment contracts.",
                "Failed to expire ended employment contracts."
        );
    }


}
