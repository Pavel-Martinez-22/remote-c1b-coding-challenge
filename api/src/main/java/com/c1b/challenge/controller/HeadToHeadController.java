package com.c1b.challenge.controller;

import org.springframework.http.ResponseEntity;

public interface HeadToHeadController {
    ResponseEntity<String> getList() throws Exception;
}
