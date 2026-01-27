package com.project.infrastructure.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.project.application.usersession.service.caching.CachedUserSessionClient;
import com.project.application.usersession.service.caching.CachedUserSessionServer;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
@EnableCaching
public class CacheConfig {
    private final TokenConfig tokenConfig;

    public CacheConfig(TokenConfig tokenConfig) {
        this.tokenConfig = tokenConfig;
    }



    @Bean
    public Cache<String, Integer> temporaryRateLimitCache() {
        return Caffeine.newBuilder()
                .expireAfterWrite(7, TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
    }



    @Bean
    public Cache<String, Integer> temporaryLoginCache() {
        return Caffeine.newBuilder()
                .expireAfterWrite(7, TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
    }

    @Bean
    public Cache<String, Integer> temporaryTokenBlacklistCache() {
        return Caffeine.newBuilder()
                .expireAfterWrite(20, TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
    }

    @Bean
    public Cache<Long, CachedUserSessionServer> userSessionCacheServer() {
        return Caffeine.newBuilder()
                .expireAfterWrite(tokenConfig.getSessionTokenLifeTime(), TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
    }


    @Bean
    public Cache<Long, CachedUserSessionClient> userSessionCacheClient() {
        return Caffeine.newBuilder()
                .expireAfterWrite(tokenConfig.getSessionTokenLifeTime(), TimeUnit.MINUTES)
                .maximumSize(1000)
                .build();
    }



    @Bean
    public Caffeine<Object, Object> serviceCache() {
        return Caffeine.newBuilder()
                .expireAfterWrite(30, TimeUnit.MINUTES)
                .maximumSize(1000);
    }

    @Bean
    public CacheManager cacheManager(Caffeine<Object, Object> caffeine) {
        CaffeineCacheManager manager = new CaffeineCacheManager(
                "allEmployees",
                "employeeList",
                "employees",
                "currentEmployee",
                "currentEmployeeManager",
                "descendingEmployees",
                "ascendingEmployees",
                "salaryHistory",
                "allSalaryHistory",
                "salaryHistoryList",
                "allCurrentLoggedsSalaryHistory",
                "userAccountList",
                "allUserAccounts",
                "userAccounts",
                "currentLoggedsUserAccount",
                "employmentContracts",
                "employmentContractList",
                "allEmploymentContracts",
                "allCurrentLoggedsEmploymentContracts",
                "departments",
                "allDepartments",
                "departmentList",
                "currentDepartment",
                "auditLogs",
                "auditLogList",
                "allAuditLogs",
                "attendances",
                "attendanceList",
                "allAttendances",
                "descendingAttendances",
                "ascendingAttendances",
                "currentEmployeeAttendance",
                "userSessions",
                "allUserSessions",
                "userSessionList"

        );
        manager.setCaffeine(caffeine);
        return manager;
    }
}
