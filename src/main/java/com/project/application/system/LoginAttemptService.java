package com.project.application.system;

import com.github.benmanes.caffeine.cache.Cache;
import com.project.core.caffeinehelper.CaffeineHelper;
import com.project.infrastructure.config.LoginConfig;
import com.project.infrastructure.GlobalLogger;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class LoginAttemptService {
    private final StringRedisTemplate stringRedisTemplate;
    private final GlobalLogger globalLogger;
    private final LoginConfig loginConfig;
    private final Cache<String, Integer> temporaryLoginCache;


    public LoginAttemptService(StringRedisTemplate stringRedisTemplate,
                               GlobalLogger globalLogger,
                               LoginConfig loginConfig,

                               @Qualifier(value = "temporaryLoginCache")
                               Cache<String, Integer> temporaryLoginCache) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.globalLogger = globalLogger;
        this.loginConfig = loginConfig;
        this.temporaryLoginCache = temporaryLoginCache;

    }





    private String lockedIp(final String ip) {
        return "login:locked:" + ip;
    }

    private String attemptIp(final String ip) {
        return "login:attempted:" + ip;
    }

    public void setLoginAttempt(final String ip) {
        String attempted = attemptIp(ip);
        String lockedIp = lockedIp(ip);

        try {
            Long count = stringRedisTemplate.opsForValue().increment(attempted);

            if (count != null) {
                stringRedisTemplate.expire(attempted,
                        Duration.ofMinutes(loginConfig.getAttemptsInactiveMinutes()));



                if (count >= loginConfig.getMaxAttempts()) {
                    stringRedisTemplate.opsForValue().set(lockedIp, "true",
                            Duration.ofMinutes(loginConfig.getLockMinutes()));
                    stringRedisTemplate.delete(attempted);
                    globalLogger.globalLog("Locked login attempt.", ip, true);
                }
            }
        }catch (RedisConnectionFailureException e) {
            Integer count = CaffeineHelper.increment(temporaryLoginCache, attempted);

            if (count != null && count >= loginConfig.getMaxAttempts()) {
                Integer getBlacklist = temporaryLoginCache.getIfPresent(
                        lockedIp(ip)
                );
                if (getBlacklist == null) {
                    temporaryLoginCache.put(lockedIp, 1);
                    temporaryLoginCache.invalidate(attempted);

                }

            }
        }


    }

    public boolean isLockedLogin(final String ip) {
        try {
            return Boolean
                    .TRUE
                    .equals(stringRedisTemplate.hasKey(lockedIp(ip)));
        }catch (RedisConnectionFailureException e) {
            return temporaryLoginCache.getIfPresent(lockedIp(ip)) != null;
        }

    }

    public void clear(final String ip) {
        try {
            stringRedisTemplate.delete(attemptIp(ip));
            stringRedisTemplate.delete(lockedIp(ip));
        }catch (RedisConnectionFailureException e) {
            temporaryLoginCache.invalidate(attemptIp(ip));
            temporaryLoginCache.invalidate(lockedIp(ip));
        }

    }



}
