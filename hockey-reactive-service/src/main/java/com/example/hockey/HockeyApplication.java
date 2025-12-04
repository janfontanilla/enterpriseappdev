/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.hockey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class HockeyApplication {
    public static void main(String[] args) {
        SpringApplication.run(HockeyApplication.class, args);
    }
}

