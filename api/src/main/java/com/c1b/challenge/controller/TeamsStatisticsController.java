package com.c1b.challenge.controller;
import com.c1b.challenge.struct.TeamStatistics;

import java.util.List;
import org.springframework.http.ResponseEntity;

public interface TeamsStatisticsController {
    ResponseEntity<List<TeamStatistics>>getStatisticsList(int season, int opponent) throws Exception;
}
