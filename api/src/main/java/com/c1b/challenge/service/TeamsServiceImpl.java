package com.c1b.challenge.service;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TeamsServiceImpl implements TeamsService {

    private static final String API_URL = "https://v1.hockey.api-sports.io/teams";
    private static final RestTemplate rt = new RestTemplate();

    @Autowired
    private Environment env;

    @Override
    public JSONArray getTeamsList(int season) throws Exception {
        ResponseEntity<String> response = makeRequest(season);
        JSONObject responseJson = new JSONObject(response.getBody());
        int results = responseJson.getInt("results");
        if (response.getStatusCode().is2xxSuccessful() && results != 0) {
            return formatTeams(responseJson.getJSONArray("response"));
        }

        throw new Exception(response.getBody());
    }

    private ResponseEntity<String> makeRequest(int season) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=" + season, HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    private JSONArray formatTeams(JSONArray toFormat) {
        JSONArray formatted = new JSONArray();

        for (int i = 0; i < toFormat.length(); i++) {
            JSONObject team = toFormat.getJSONObject(i);
            JSONObject formattedTeam = new JSONObject();

            formattedTeam.put("teamID", team.getInt("id"));
            formattedTeam.put("name", team.getString("name"));
            
            String founded = team.isNull("founded") ? "Unknown" : String.valueOf(team.getInt("founded")); 
            formattedTeam.put("founded", founded);

            JSONObject arena = team.getJSONObject("arena"); 
            String location = arena.isNull("location") ? "Unknown" : arena.getString("location"); 
            formattedTeam.put("city", location);

            formatted.put(formattedTeam);
        }

        return formatted;
    }
}
