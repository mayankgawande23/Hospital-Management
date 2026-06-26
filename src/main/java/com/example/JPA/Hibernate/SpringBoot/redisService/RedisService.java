package com.example.JPA.Hibernate.SpringBoot.redisService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.ObjectError;
import tools.jackson.databind.ObjectMapper;

@Service
public class RedisService {
    @Autowired
    private RedisTemplate redisTemplate;

    public <T> T get(String key, Class<T> clazz) {
       try{
           Object o = redisTemplate.opsForValue().get(key);
           if (o == null) {
               return null;
           }
           ObjectMapper objectMapper = new ObjectMapper();
           return objectMapper.readValue(o.toString(), clazz);
       } catch (Exception e) {
           e.printStackTrace();

    }
      return null;
}

public void set(String key, Object o, long timelimit){
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonValue = objectMapper.writeValueAsString(o);
            redisTemplate.opsForValue().set(key, jsonValue, timelimit);
        } catch (Exception e) {
            e.printStackTrace();
        }
}
}
