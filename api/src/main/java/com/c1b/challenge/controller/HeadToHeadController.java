package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

public interface HeadToHeadController {
    ResponseEntity<String> getList(@RequestParam int season, @RequestParam int opponentTeamId) throws Exception;
}
