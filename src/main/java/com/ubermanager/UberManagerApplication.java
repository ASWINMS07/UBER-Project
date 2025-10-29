package com.ubermanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UberManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(UberManagerApplication.class, args);
        System.out.println("✅ Uber-Style Ride Management System started on http://localhost:8080");
    }
}
