package com.momentec.m3pim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class M3PimDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(M3PimDemoApplication.class, args);
    }
}
