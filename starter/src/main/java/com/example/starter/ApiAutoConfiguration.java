package com.example.starter;

import com.example.core.ApiServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Auto-configuration class for the starter module.
 * This module provides auto-configuration and easy integration.
 */
@Configuration
public class ApiAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public ApiServiceImpl apiService() {
        return new ApiServiceImpl();
    }
}
