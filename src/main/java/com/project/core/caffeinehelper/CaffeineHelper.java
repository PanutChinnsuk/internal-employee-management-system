package com.project.core.caffeinehelper;

import com.github.benmanes.caffeine.cache.Cache;

public final class CaffeineHelper {

    public static Integer increment(Cache<String, Integer> cache, String key) {
        Integer current = cache.getIfPresent(key);
        if (current == null) {
            cache.put(key, 1);
        }else {
            cache.put(key, current + 1);
        }

        return cache.getIfPresent(key);
    }


}
