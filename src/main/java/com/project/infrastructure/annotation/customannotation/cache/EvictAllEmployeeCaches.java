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
                @CacheEvict(value = "employees", allEntries = true),
                @CacheEvict(value = "employeeList", allEntries = true),
                @CacheEvict(value = "allEmployees", allEntries = true),
                @CacheEvict(value = "currentEmployee", allEntries = true),
                @CacheEvict(value = "descendingEmployees", allEntries = true),
                @CacheEvict(value = "ascendingEmployees", allEntries = true),
                @CacheEvict(value = "currentEmployeeManager", allEntries = true)
        }
)
public @interface EvictAllEmployeeCaches {
}
