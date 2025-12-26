package com.c1b.challenge.service;

import org.json.JSONArray;

public interface HeadToHeadService {
    
    JSONArray getHeadToHeadList(int season, int opponentTeamId) throws Exception;
}
