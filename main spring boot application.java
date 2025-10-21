package com.smartwings;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * SmartWings Airline Management System
 * Main Spring Boot Application Class
 * 
 * This application provides a comprehensive airline management system
 * with features for flight booking, passenger management, staff scheduling,
 * and administrative operations.
 * 
 * @author SmartWings Development Team
 * @version 1.0.0
 * @since 2024
 */
@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
@EnableJpaRepositories(basePackages = "com.smartwings.repository")
@ComponentScan(basePackages = "com.smartwings")
@EnableAsync
@EnableScheduling
public class SmartWingsApplication {

    /**
     * Main method to start the SmartWings application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Set system properties for development
        System.setProperty("spring.profiles.active", "dev");
        System.setProperty("server.port", "8080");
        
        // Banner and startup message
        System.out.println("=".repeat(60));
        System.out.println("    SmartWings Airline Management System");
        System.out.println("    Starting Application...");
        System.out.println("=".repeat(60));
        
        try {
            SpringApplication.run(SmartWingsApplication.class, args);
            
            System.out.println("=".repeat(60));
            System.out.println("    SmartWings Application Started Successfully!");
            System.out.println("    Server running on: http://localhost:8080");
            System.out.println("    API Documentation: http://localhost:8080/swagger-ui.html");
            System.out.println("=".repeat(60));
            
        } catch (Exception e) {
            System.err.println("Failed to start SmartWings Application: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}