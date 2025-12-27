package com.c1b.challenge.controller;
import com.c1b.challenge.struct.TeamStatistics;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
    public ResponseEntity<List<TeamStatistics>> getStatisticsList(@RequestParam int season, @RequestParam int opponent) throws Exception {
        return ResponseEntity.ok(teamsStatisticsService.getTeamsStatisticsList(season, opponent));
    }
}
