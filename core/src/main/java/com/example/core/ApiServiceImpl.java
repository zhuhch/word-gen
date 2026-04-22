package com.example.core;

import com.example.api.ApiService;
import org.springframework.stereotype.Service;

/**
 * Implementation of ApiService in the Core module.
 * This module contains business logic and implementations.
 */
@Service
public class ApiServiceImpl implements ApiService {

    @Override
    public String process(String input) {
        // Business logic implementation
        return "Processed: " + input;
    }
}
