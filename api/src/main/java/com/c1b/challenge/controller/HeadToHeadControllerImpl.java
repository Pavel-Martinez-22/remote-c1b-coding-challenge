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

import com.c1b.challenge.service.HeadToHeadService;

@RestController()
@CrossOrigin(origins = "http://localhost:1234")
@RequestMapping(path = "/games", produces = MediaType.APPLICATION_JSON_VALUE)
public class HeadToHeadControllerImpl implements HeadToHeadController {

    @Autowired
    private HeadToHeadService headToHeadService;

    @GetMapping("/headtohead")
    public ResponseEntity<String> getList(@RequestParam int season, @RequestParam int opponentTeamId) throws Exception {
        JSONArray list = headToHeadService.getHeadToHeadList(season, opponentTeamId);
        return new ResponseEntity<>(list.toString(), HttpStatus.OK);
    }
    
}
