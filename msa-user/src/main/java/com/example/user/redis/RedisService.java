package com.example.user.redis;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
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
    public void save(String id, String refreshToken) {
        //해시키=id, 키=값, 키=값
        hashOperations.put(id, "refresh" ,refreshToken); //해시키, 키, 값
        hashOperations.put(id, "userName" , "홍순자"); //해시키, 키, 값
        //redisTemplate.expire(id, 30, TimeUnit.MINUTES); //TTL 30분
        redisTemplate.expire(id, 7, TimeUnit.DAYS); //TTL 7일
    }

    //레디스 조회 예시
    public String getUser(String id) {
        return (String)hashOperations.get(id, "refresh"); //없으면 null반환
    }
}
