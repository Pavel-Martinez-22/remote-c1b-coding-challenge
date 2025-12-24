package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;

public interface TeamsController {
    ResponseEntity<String> getList() throws Exception;
}
