package com.project.infrastructure.annotation.customannotation.cache;


import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Caching;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.TYPE})
@Caching(
        evict = {
                @CacheEvict(value = "departmentList", allEntries = true),
                @CacheEvict(value = "allDepartments", allEntries = true),
                @CacheEvict(value = "departments", allEntries = true),
                @CacheEvict(value = "currentDepartment", allEntries = true)
        }
)
public @interface EvictAllDepartmentCaches {
}
