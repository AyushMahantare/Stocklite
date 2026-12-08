package com.stocklite.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map<String, Object> checkHealth() {

        Map<String, Object> response = new HashMap<>();

        response.put("success", true);
        response.put("message", "StockLite backend is running!");
        response.put("application", "StockLite");

        return response;
    }
}