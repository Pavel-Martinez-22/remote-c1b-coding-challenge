package com.c1b.challenge.controller;

import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@CrossOrigin(origins = "http://localhost:1234")
@RequestMapping(path = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
public class HealthCheckControllerImpl implements HealthCheckController {

    @GetMapping("/check")
    public ResponseEntity<String> healthCheck() {
        JSONObject respObject = new JSONObject();
        respObject.put("healthy", true);
        return new ResponseEntity<>(respObject.toString(), HttpStatus.OK);
    }
    
}
