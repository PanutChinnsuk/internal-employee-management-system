package com.project.infrastructure.annotation.customannotationhandler;


import com.project.infrastructure.config.TransactionOperationConfig;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import com.project.core.exception.BulkOperationExceeded;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.List;


@Aspect
@Component
public class BulkOperationLimitAspect {
    private final TransactionOperationConfig transactionOperationConfig;

    public BulkOperationLimitAspect(TransactionOperationConfig transactionOperationConfig) {
        this.transactionOperationConfig = transactionOperationConfig;
    }


    @Before(value = "@annotation(bulkOperationLimit)")
    public void bulkOperationExceed(JoinPoint joinPoint,
                                    BulkOperationLimit bulkOperationLimit) {
        Object[] parameters = joinPoint.getArgs();


        if (parameters != null) {

            for (int i = 0; i < parameters.length; i++) {
                if (parameters[i] instanceof List<?> list) {
                    if (list.size() > transactionOperationConfig.getBulkOperationCallMax()) {
                        throw new BulkOperationExceeded("Maximum bulk operation call exceeded.");
                    }
                }
            }
        }

    }
}
