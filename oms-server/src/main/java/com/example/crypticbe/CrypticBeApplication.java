package com.example.crypticbe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CrypticBeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrypticBeApplication.class, args);
    }

}
