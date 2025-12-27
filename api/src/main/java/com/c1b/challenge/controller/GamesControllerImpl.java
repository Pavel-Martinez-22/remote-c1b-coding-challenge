package com.c1b.challenge.controller;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.c1b.challenge.service.GamesService;

@RestController()
@CrossOrigin(origins = "http://localhost:1234")
@RequestMapping(path = "/games", produces = MediaType.APPLICATION_JSON_VALUE)
public class GamesControllerImpl implements GamesController {

    @Autowired
    private GamesService gamesService;

    @GetMapping
    public ResponseEntity<String> getList(@RequestParam int season) throws Exception {
        JSONArray list = gamesService.getGamesList(season);
        return new ResponseEntity<>(list.toString(), HttpStatus.OK);
    }
    
}
