package com.c1b.challenge.service;
import com.c1b.challenge.struct.TeamStatistics;

import java.util.List;

public interface TeamsStatisticsService {
    
    List<TeamStatistics> getTeamsStatisticsList(int season, int opponent) throws Exception;
}
