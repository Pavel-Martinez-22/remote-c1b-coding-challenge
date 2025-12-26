package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

public interface TeamsStatisticsController {
    ResponseEntity<String> getStatisticsList(@RequestParam int season, @RequestParam int opponentTeamId) throws Exception;
}
