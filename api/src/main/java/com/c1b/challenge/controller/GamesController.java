package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

public interface GamesController {
    ResponseEntity<String> getList(@RequestParam int season) throws Exception;
}
