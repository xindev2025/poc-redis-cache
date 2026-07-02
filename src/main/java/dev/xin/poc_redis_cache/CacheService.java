package dev.xin.poc_redis_cache;

import java.time.Duration;
import java.util.function.Supplier;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import tools.jackson.databind.ObjectMapper;

@Service
public class CacheService {
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public CacheService(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public <T> T getOrSet(String key, Class<T> clazz, Supplier<T> fetchFn, Duration duration) {
        try {
            String cachedData = redisTemplate.opsForValue().get(key);

            if (cachedData != null) {
                return objectMapper.readValue(cachedData, clazz);
            }

            T newData = fetchFn.get();
            String jsonToCache = objectMapper.writeValueAsString(newData);
            redisTemplate.opsForValue().set(key, jsonToCache, duration);

            return newData;

        } catch (Exception _) {
            return fetchFn.get();
        }
    }
}
