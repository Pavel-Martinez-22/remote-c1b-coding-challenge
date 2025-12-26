package com.c1b.challenge.service;
import com.c1b.challenge.struct.TeamInfo;

import java.util.List;

public interface TeamsService {
    
    List<TeamInfo> getTeamsList(int season) throws Exception;
}
