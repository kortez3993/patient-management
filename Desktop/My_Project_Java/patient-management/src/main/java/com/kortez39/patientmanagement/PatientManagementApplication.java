package com.kortez39.patientmanagement;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PatientManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientManagementApplication.class, args);
    }

    @Bean
    public CommandLineRunner testServices() {
        return args -> {
            System.out.println("=== Application Started Successfully ===");
            // Здесь можно добавить тесты сервисов
        };
    }
}