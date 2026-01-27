package com.project.infrastructure.annotation.customannotationhandler;


import com.project.infrastructure.service.TransactionService;
import com.project.application.auditlog.service.AuditLogCreateService;
import com.project.infrastructure.annotation.customannotation.audit.Audit;
import com.project.infrastructure.annotation.customannotation.audit.PostAudit;
import com.project.infrastructure.annotation.customannotation.audit.TargetAuditId;
import com.project.infrastructure.GlobalLogger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

@Aspect
@Component
public class AuditLogAspect {
    private final AuditLogCreateService auditLogCreateService;
    private final TransactionService transactionService;
    private final GlobalLogger globalLogger;


    public AuditLogAspect(AuditLogCreateService auditLogCreateService,
                          TransactionService transactionService,
                          GlobalLogger globalLogger) {
        this.auditLogCreateService = auditLogCreateService;
        this.transactionService = transactionService;
        this.globalLogger = globalLogger;
    }



    @Around("@annotation(audit)")
    public Object logAudit(ProceedingJoinPoint joinPoint,
                           Audit audit) throws Throwable {
        Object[] parameters = joinPoint.getArgs();
        String action = audit.action();
        String targetTable = audit.targetTable();




        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        Annotation[][] methodAnnotation = method.getParameterAnnotations();




        Long targetId = null;

        for (int i = 0; i < parameters.length; i++) {
            for (Annotation an : methodAnnotation[i]) {
                if (an instanceof TargetAuditId) {
                    if (!(parameters[i] instanceof Long)) {
                        throw new IllegalStateException("@TargetAuditId must be annotated in Long parameter type.");
                    }

                    targetId = (Long) parameters[i];
                    break;
                }
            }
            if (targetId != null) {
                break;
            }
        }


        Object result = joinPoint.proceed();

        try {
            Long finalTargetId = targetId;
            Runnable success = () -> auditLogCreateService.createAuditLog(action, targetTable, finalTargetId);

            Runnable failure = () -> auditLogCreateService.createAuditLog("FAILED TO " + action, targetTable, finalTargetId);

            transactionService.transactionLog(success, failure);
        } catch (Exception e) {
            globalLogger.globalLog("Failed to schedule audit logging.", e, true);
        }


        return result;



    }

    @AfterReturning("@annotation(postAudit)")
    public void postLogAudit(PostAudit postAudit) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String action = postAudit.action();
        String targetTable = postAudit.targetTable();

        if (auth != null && auth.isAuthenticated()) {

            auditLogCreateService.createAuditLog(action, targetTable, null);
        }

    }


}
