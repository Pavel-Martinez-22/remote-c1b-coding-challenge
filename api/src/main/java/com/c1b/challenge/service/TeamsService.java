package com.c1b.challenge.service;

import org.json.JSONArray;

public interface TeamsService {
    
    JSONArray getTeamsList(int season) throws Exception;
}
