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

import com.c1b.challenge.service.TeamsStatisticsService;

@RestController
@CrossOrigin(origins = "http://localhost:1234")
@RequestMapping(path = "/teams", produces = MediaType.APPLICATION_JSON_VALUE)
public class TeamsStatisticsControllerImpl implements TeamsStatisticsController {

   @Autowired 
   private TeamsStatisticsService teamsStatisticsService;

    @GetMapping("/statistics")
    public ResponseEntity<String> getStatisticsList(@RequestParam int season, @RequestParam int opponentTeamId) throws Exception {
        JSONArray list = teamsStatisticsService.getTeamsStatistics(season, opponentTeamId);
        return new ResponseEntity<>(list.toString(), HttpStatus.OK);
    }
}
