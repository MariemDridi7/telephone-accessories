package com.accessories;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;

@SpringBootApplication(exclude = RedisRepositoriesAutoConfiguration.class)
public class TelephoneAccessoriesApplication {
    public static void main(String[] args) {
        SpringApplication.run(TelephoneAccessoriesApplication.class, args);
    }
}