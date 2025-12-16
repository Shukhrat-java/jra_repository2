package com.example.jpaproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JpaProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(JpaProjectApplication.class, args);
        System.out.println("JPA Repository Project is launched!");
        System.out.println("Available at: http://localhost:8080");
    }
}