package com.project.application.salaryhistory.service;


import com.project.application.salaryhistory.SalaryHistoryManager;
import com.project.application.system.CurrentUserService;
import com.project.application.useraccount.service.util.UserAccountFinderService;
import com.project.core.AuditLogTargetTables;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.infrastructure.GlobalLogger;
import com.project.infrastructure.model.Employee;
import com.project.infrastructure.model.SalaryHistory;
import com.project.infrastructure.model.UserAccount;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class SalaryHistoryCreateService {

    private final UserAccountFinderService userAccountFinderService;
    private final SalaryHistoryManager salaryHistoryManager;
    private final CurrentUserService currentUserService;
    private final GlobalLogger globalLogger;


    public SalaryHistoryCreateService(UserAccountFinderService userAccountFinderService,
                                      SalaryHistoryManager salaryHistoryManager,
                                      GlobalLogger globalLogger,
                                      CurrentUserService currentUserService) {
        this.userAccountFinderService = userAccountFinderService;
        this.salaryHistoryManager = salaryHistoryManager;
        this.globalLogger = globalLogger;
        this.currentUserService = currentUserService;
    }




    @Audit(action = "CREATE_SALARY_HISTORY", targetTable = AuditLogTargetTables.SalaryHistory)
    public void createSalaryHistory(@TargetAuditId final Long employeeId,
                                                                final Employee employee,
                                                                final BigDecimal oldSalary,
                                                                final BigDecimal newSalary,
                                                                final String optionalNote) {
        Long currentUserId = currentUserService.getCurrentUserAccountId();

        UserAccount currentAccount = userAccountFinderService
                .getActiveUserAccount(currentUserId);

        Employee changedBy = currentAccount.getEmployee();


        SalaryHistory salaryHistory = new SalaryHistory(
                employee,
                oldSalary,
                newSalary,
                changedBy,
                optionalNote
        );


        salaryHistoryManager.save(salaryHistory);

        globalLogger.transactionLog("Create salary history for employee id: " + employeeId,
                "Failed to create salary history for employee id: " + employeeId);

    }



}
