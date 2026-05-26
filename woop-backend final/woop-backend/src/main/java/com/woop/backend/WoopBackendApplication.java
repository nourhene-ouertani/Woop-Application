package com.woop.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.woop.backend")
public class WoopBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(WoopBackendApplication.class, args);
    }
}