package com.project.application.system;

import com.github.benmanes.caffeine.cache.Cache;
import com.project.infrastructure.security.jwttoken.JwtClaimExtractor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.TimeUnit;

@Service
public class JwtTokenBlacklistService {
    private final StringRedisTemplate stringRedisTemplate;
    private final JwtClaimExtractor jwtClaimExtractor;
    private final Cache<String, Integer> temporaryTokenBlacklistCache;

    public JwtTokenBlacklistService(StringRedisTemplate stringRedisTemplate,
                                    JwtClaimExtractor jwtClaimExtractor,
                                    @Qualifier(value = "temporaryTokenBlacklistCache")
                                    Cache<String, Integer> temporaryTokenBlacklistCache) {
        this.stringRedisTemplate = stringRedisTemplate;
        this.jwtClaimExtractor = jwtClaimExtractor;
        this.temporaryTokenBlacklistCache = temporaryTokenBlacklistCache;
    }



    private String blacklistedToken(String token) {
        return "blacklisted:" + token;
    }


    public void blacklistToken(String token) {
        String tokenUUID = jwtClaimExtractor.getTokenUUID(token);

        Instant expireTime = jwtClaimExtractor.getTokenExpireTime(token);

        Long secondTilExpired = Instant.now().until(expireTime, ChronoUnit.SECONDS);

        String key = blacklistedToken(tokenUUID);

        try {
            if (secondTilExpired > 0) {
                stringRedisTemplate.opsForValue().set(key,
                        "true", secondTilExpired, TimeUnit.SECONDS);
            }
        }catch (RedisConnectionFailureException e) {
            if (secondTilExpired > 0) {
                temporaryTokenBlacklistCache.put(key, 1);
            }

        }

    }

    public boolean isTokenBlacklisted(String tokenUUID) {
        String key = blacklistedToken(tokenUUID);
        try {
            return Boolean.TRUE.equals(stringRedisTemplate.hasKey(key));
        }catch (RedisConnectionFailureException e) {
            return temporaryTokenBlacklistCache.getIfPresent(key) != null;
        }

    }
}
