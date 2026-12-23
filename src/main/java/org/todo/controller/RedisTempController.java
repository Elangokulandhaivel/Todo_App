package org.todo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.todo.service.RedisService;

@RestController
@RequestMapping("/redis")
public class RedisTempController {
    @Autowired
    private RedisService redisService;
    @PostMapping("/set")
    public String setRedisValue(@RequestParam(name = "value") String value){
        redisService.setValue("TestValue",value);
        return "success";
    }
    @GetMapping("/get")
    public String getRedisValue(@RequestParam(name = "key") String key){
        return redisService.getValue(key);
    }
}
