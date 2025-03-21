package com;  // This is the base package for the application

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 *    This is the main entry point for the Spring Boot application.
 * - `@SpringBootApplication` enables auto-configuration, component scanning, and configuration support.
 */
@SpringBootApplication
public class MainApp {
    public static void main(String[] args) {
        // Starts the Spring Boot application
        SpringApplication.run(MainApp.class, args);
    }
}
