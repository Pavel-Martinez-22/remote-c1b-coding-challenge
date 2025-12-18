package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;

public interface GamesController {
    ResponseEntity<String> getList() throws Exception;
}
