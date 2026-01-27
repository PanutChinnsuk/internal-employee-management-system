package com.project.infrastructure.service;

import com.github.benmanes.caffeine.cache.Cache;
import com.project.core.caffeinehelper.CaffeineHelper;
import com.project.infrastructure.config.TransactionOperationConfig;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RateLimitService {
    private final StringRedisTemplate stringRedisTemplate;
    private final TransactionOperationConfig transactionOperationConfig;
    private final Cache<String, Integer> temporaryRateLimitCache;

    public RateLimitService(StringRedisTemplate stringRedisTemplate,
                            TransactionOperationConfig transactionOperationConfig,

                            @Qualifier(value = "temporaryRateLimitCache")
                                 Cache<String, Integer> temporaryRateLimitCache) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.transactionOperationConfig = transactionOperationConfig;
        this.temporaryRateLimitCache = temporaryRateLimitCache;
    }



    public boolean isReachedRateLimit(String key) {

        String rateKey = "rate:limit:" + key;

        try {
            Long rate  = stringRedisTemplate.opsForValue().increment(rateKey);

            if (rate == 1) {
                stringRedisTemplate.expire(rateKey, Duration.ofMinutes(transactionOperationConfig.getRateLimitResetMinutes()));
            }

            return rate >= transactionOperationConfig.getRateLimitMax();
        }catch (RedisConnectionFailureException e) {

            Integer incremented = CaffeineHelper.increment(temporaryRateLimitCache,
                    rateKey);
            return Boolean.TRUE.equals(incremented != null &&
                    incremented >= transactionOperationConfig.getRateLimitMax());


        }

    }
}
