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
                @CacheEvict(value = "employmentContracts", allEntries = true),
                @CacheEvict(value = "employmentContractList", allEntries = true),
                @CacheEvict(value = "allEmploymentContracts", allEntries = true),
                @CacheEvict(value = "allCurrentLoggedsEmploymentContracts", allEntries = true)
        }
)
public @interface EvictAllEmploymentContractCaches {
}
