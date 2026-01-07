package com.example.user.redis;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    //레디스 템플릿
    private RedisTemplate<String, Object> redisTemplate;

    //레디스 해시 type 저장할때 사용 템플릿<해시키, 키, 값>
    private HashOperations<String, String, Object> hashOperations;

    public RedisService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.hashOperations = redisTemplate.opsForHash();
    }

    //레디스 해시 type 저장기능 예시
    public void save(String id, String token) {
        hashOperations.put(id, "refresh", token);
        hashOperations.put(id, "userName", "홍순자");
        redisTemplate.expire(token, 30, TimeUnit.MINUTES); //TTL
    }

    public String getUser(String id) {
        return (String)hashOperations.get(id, "refresh");
    }
}
