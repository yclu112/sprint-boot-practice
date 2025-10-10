package top.yclu.boot.redis.entity;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;


import java.util.concurrent.TimeUnit;


@SpringBootTest
class StudentTest {
    @Resource
    private RedisTemplate<String,Student> redisTemplate;

    @Test
    void testStudent(){
        Address address = Address.builder()
                .city("广东省")
                .province("深圳市")
                .build();
        Student student = Student.builder()
                .id("1")
                .name("yclu").
                address(address).build();
        redisTemplate.opsForValue().set("stu1",student,10, TimeUnit.SECONDS);
    }
}