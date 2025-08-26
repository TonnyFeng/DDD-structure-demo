package com.tonny.cola.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.tonny.cola.order")
public class ColaOrderApplication {
    public static void main(String[] args) {
        SpringApplication.run(ColaOrderApplication.class, args);
    }
}
