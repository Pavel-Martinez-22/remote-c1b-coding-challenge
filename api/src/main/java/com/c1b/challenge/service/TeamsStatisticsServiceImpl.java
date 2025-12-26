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
public class TeamsStatisticsServiceImpl implements TeamsStatisticsService {

    private static final String API_URL = "https://v1.hockey.api-sports.io/teams/statistics";
    private static final RestTemplate rt = new RestTemplate();

    @Autowired
    private Environment env;

    @Override
    public JSONArray getTeamsStatistics() throws Exception {

      
        ResponseEntity<String> responseHomeTeam =  makeHomeTeamRequest();
        ResponseEntity<String> responseAwayTeam = makeAwayTeamRequest();

        JSONObject responseJsonHomeTeam = new JSONObject(responseHomeTeam.getBody());
        int resultsHomeTeam = responseJsonHomeTeam.getInt("results");

         JSONObject responseJsonAwayTeam = new JSONObject(responseAwayTeam.getBody());
        int resultsAwayTeam = responseJsonAwayTeam.getInt("results");

        if (responseHomeTeam.getStatusCode().is2xxSuccessful() && resultsHomeTeam != 0 && responseAwayTeam.getStatusCode().is2xxSuccessful() && resultsAwayTeam != 0) {
            return formatStatistics(responseJsonHomeTeam.getJSONObject("response"), responseJsonAwayTeam.getJSONObject("response"));
        }

        throw new Exception(responseHomeTeam.getBody());
    }

    private ResponseEntity<String> makeHomeTeamRequest() {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=2023&team=702", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }
    
    
    private ResponseEntity<String> makeAwayTeamRequest() {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=2023&team=673", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    

    private JSONArray formatStatistics(JSONObject toFormatHomeTeam, JSONObject toFormatAwayTeam) {
        JSONArray formatted = new JSONArray();
        JSONObject homeTeam = toFormatHomeTeam;
        JSONObject awayTeam = toFormatAwayTeam;
        JSONObject formattedTeams = new JSONObject();

        //HomeTeam details
        formattedTeams.put("homeTeam", homeTeam.getJSONObject("team").getString("name"));
        formattedTeams.put("homeTeamLogo", homeTeam.getJSONObject("team").getString("logo"));
        formattedTeams.put("homeTeamCountry",homeTeam.getJSONObject("country").getString("name"));
        formattedTeams.put("homeTeamCountryFlag",homeTeam.getJSONObject("country").getString("flag"));
        formattedTeams.put("homeTeamTotalGames",homeTeam.getJSONObject("games").getJSONObject("played").getInt("all"));
        formattedTeams.put("homeTeamWinPercentage",homeTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"));
        formattedTeams.put("homeTeamLossPercentage",homeTeam.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"));
        formattedTeams.put("homeTotalTeamGoals", homeTeam.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));
        
        //AwayTeam details
        formattedTeams.put("awayTeam", awayTeam.getJSONObject("team").getString("name"));
        formattedTeams.put("awayTeamLogo", awayTeam.getJSONObject("team").getString("logo"));
        formattedTeams.put("awayTeamCountry", awayTeam.getJSONObject("country").getString("name"));
        formattedTeams.put("awayTeamCountryFlag", awayTeam.getJSONObject("country").getString("flag"));
        formattedTeams.put("awayTeamTotalGames", awayTeam.getJSONObject("games").getJSONObject("played").getInt("all"));
        formattedTeams.put("awayTeamWinPercentage", awayTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"));
        formattedTeams.put("awayTeamLossPercentage", awayTeam.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"));
        formattedTeams.put("awayTotalTeamGoals", awayTeam.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));


        formatted.put(formattedTeams);

        return formatted;
    }
}

