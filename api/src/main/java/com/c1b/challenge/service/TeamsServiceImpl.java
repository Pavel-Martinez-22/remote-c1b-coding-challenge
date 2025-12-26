package com.c1b.challenge.service;
import com.c1b.challenge.struct.TeamInfo;

import java.util.List;
import java.util.ArrayList;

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
    public List<TeamInfo> getTeamsList(int season) throws Exception {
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

    private List<TeamInfo> formatTeams(JSONArray toFormat) {
        List<TeamInfo> teams = new ArrayList<>();

        for (int i = 0; i < toFormat.length(); i++) {
            JSONObject teamJSON = toFormat.getJSONObject(i);

            int teamId = teamJSON.getInt("id");
            String name = teamJSON.getString("name");

            String foundedYear = teamJSON.isNull("founded") ? "Unknown" : String.valueOf(teamJSON.getInt("founded"));

     

            JSONObject arena = teamJSON.getJSONObject("arena"); 

            
            String city = arena.isNull("location") ? "Unknown" : arena.getString("location");

            TeamInfo formattedTeam = new TeamInfo(teamId, name, foundedYear, city);
            teams.add(formattedTeam);
        }

        return teams;
    }
}
