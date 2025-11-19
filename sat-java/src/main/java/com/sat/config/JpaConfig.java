package com.sat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración JPA para repositorios y transacciones
 */
@Configuration
@EnableJpaRepositories(basePackages = "com.sat.repository")
@EnableTransactionManagement
public class JpaConfig {
    // Configuración adicional de JPA si es necesaria
}
