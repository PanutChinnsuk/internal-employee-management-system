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
                @CacheEvict(value = "salaryHistory", allEntries = true),
                @CacheEvict(value = "allSalaryHistory", allEntries = true),
                @CacheEvict(value = "salaryHistoryList", allEntries = true),
                @CacheEvict(value = "allCurrentLoggedsSalaryHistory", allEntries = true)
        }
)
public @interface EvictAllSalaryHistoryCaches {
}
