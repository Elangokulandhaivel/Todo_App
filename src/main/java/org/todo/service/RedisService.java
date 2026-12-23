package org.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService {
    private final StringRedisTemplate stringRedisTemplate;
    @Autowired
    public RedisService(StringRedisTemplate stringRedisTemplate){
        this.stringRedisTemplate = stringRedisTemplate;
    }

    public void setValue(String key, String value){
        stringRedisTemplate.opsForValue().set(key,value);
    }
    public String getValue(String key){
        return stringRedisTemplate.opsForValue().get(key);
    }
}
