package com.c1b.challenge.controller;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.c1b.challenge.service.TeamsService;

@RestController
@CrossOrigin(origins = "http://localhost:1234")
@RequestMapping(path = "/teams", produces = MediaType.APPLICATION_JSON_VALUE)
public class TeamsControllerImpl implements TeamsController {

    @Autowired
    private TeamsService teamsService;

    @GetMapping("/list")
    public ResponseEntity<String> getList() throws Exception {
        JSONArray list = teamsService.getTeamsList();
        return new ResponseEntity<>(list.toString(), HttpStatus.OK);
    }
}
