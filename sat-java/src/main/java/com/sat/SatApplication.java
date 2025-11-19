package com.sat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Sistema Académico de Tesis (SAT)
 * Aplicación principal Spring Boot
 * Migrado desde Laravel PHP a Java Spring Boot
 * 
 * @author SAT Development Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class SatApplication {

    public static void main(String[] args) {
        SpringApplication.run(SatApplication.class, args);
    }
}
