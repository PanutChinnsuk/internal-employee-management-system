package com.project.infrastructure.annotation.customannotation.serviceoperation;


import com.project.infrastructure.annotation.customannotation.cache.EvictAllDepartmentCaches;
import com.project.infrastructure.annotation.customannotation.transactionoperation.BulkOperationLimit;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Transactional(isolation = Isolation.READ_COMMITTED)
@EvictAllDepartmentCaches
@BulkOperationLimit
public @interface DepartmentWriteOperation {
}
