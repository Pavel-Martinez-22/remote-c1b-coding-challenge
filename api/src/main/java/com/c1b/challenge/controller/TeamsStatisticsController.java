package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;

public interface TeamsStatisticsController {
    ResponseEntity<String> getStatistics() throws Exception;
}
