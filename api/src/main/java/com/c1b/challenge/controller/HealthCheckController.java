package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;

public interface HealthCheckController {
    ResponseEntity<String> healthCheck();
}
