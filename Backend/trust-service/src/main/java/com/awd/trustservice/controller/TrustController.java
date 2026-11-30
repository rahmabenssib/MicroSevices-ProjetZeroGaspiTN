package com.awd.trustservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/trust")
public class TrustController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from trust-service";
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "trust-service", "status", "UP");
    }
}
