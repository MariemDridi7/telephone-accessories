package com.accessories.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CacheConfig {
    // La configuration de base est suffisante
    // Les paramètres sont dans application.properties
}