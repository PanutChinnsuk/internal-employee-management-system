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
                @CacheEvict(value = "attendances", allEntries = true),
                @CacheEvict(value = "attendanceList", allEntries = true),
                @CacheEvict(value = "allAttendances", allEntries = true),
                @CacheEvict(value = "currentEmployeeAttendance", allEntries = true),
                @CacheEvict(value = "descendingAttendances", allEntries = true),
                @CacheEvict(value = "ascendingAttendances", allEntries = true)
        }
)
public @interface EvictAllAttendanceCaches {
}
