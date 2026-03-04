package com.example.sentinel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Sentinel Spring Boot Demo 应用主类
 */
@SpringBootApplication
@EnableScheduling
public class SentinelSpringBootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SentinelSpringBootDemoApplication.class, args);
    }

}

