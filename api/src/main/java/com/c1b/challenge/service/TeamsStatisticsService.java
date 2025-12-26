package com.c1b.challenge.service;

import org.json.JSONArray;

public interface TeamsStatisticsService {
    
    JSONArray getTeamsStatistics(int season, int opponentTeamId) throws Exception;
}
