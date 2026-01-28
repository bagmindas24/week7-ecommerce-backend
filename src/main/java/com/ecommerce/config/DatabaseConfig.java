package com.ecommerce.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableTransactionManagement
@EnableJpaAuditing
public class DatabaseConfig {
}