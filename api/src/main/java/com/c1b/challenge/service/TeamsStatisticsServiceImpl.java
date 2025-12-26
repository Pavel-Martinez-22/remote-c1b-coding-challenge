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

    private static final String API_URL = "https://v1.hockey.api-sports.io/games";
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
            return formatGames(responseJsonHomeTeam.getJSONArray("response"), responseJsonAwayTeam.getJSONArray("response"));
        }

        throw new Exception(responseHomeTeam.getBody());
    }

    private ResponseEntity<String> makeHomeTeamRequest() {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-rapidapi-key", apiKey);
        return rt.exchange(API_URL + "?season=2023&team=702", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }
    
    
    private ResponseEntity<String> makeAwayTeamRequest() {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-rapidapi-key", apiKey);
        return rt.exchange(API_URL + "?season=2023&team=702", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    

    private JSONArray formatGames(JSONArray toFormatHomeTeam, JSONArray toFormatAwayTeam) {
        JSONArray formatted = new JSONArray();

        for (int i = 0; i < toFormatHomeTeam.length(); i++) {
            JSONObject homeTeam = toFormatHomeTeam.getJSONObject(i);
            JSONObject awayTeam = toFormatAwayTeam.getJSONObject(i);
            JSONObject formattedTeams = new JSONObject();

            //HomeTeam details
            formattedTeams.put("homeTeam", homeTeam.getJSONObject("teams").getJSONObject("home").getString("name"));
            formattedTeams.put("homeTeamLogo", homeTeam.getJSONObject("teams").getJSONObject("home").getString("logo"));
            formattedTeams.put("homeTeamCountry",homeTeam.getJSONObject("country").getString("name"));
            formattedTeams.put("homeTeamCountryFlag",homeTeam.getJSONObject("country").getString("flag"));
            formattedTeams.put("homeTeamTotalGames",homeTeam.getJSONObject("games").getJSONObject("played").getInt("all"));
            formattedTeams.put("homeTeamWinPercentage",homeTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getInt("percentage"));
             formattedTeams.put("homeTeamLossPercentage",homeTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getInt("percentage"));
            formattedTeams.put("totalTeamGoals", homeTeam.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));
        

            //AwayTeam details
            formattedTeams.put("awayTeam", awayTeam.getJSONObject("teams").getJSONObject("away").getString("name"));
            formattedTeams.put("awayTeamLogo", awayTeam.getJSONObject("teams").getJSONObject("away").getString("logo"));
            formattedTeams.put("awayTeamCountry", awayTeam.getJSONObject("country").getString("name"));
            formattedTeams.put("awayTeamCountryFlag", awayTeam.getJSONObject("country").getString("flag"));
            formattedTeams.put("awayTeamTotalGames", awayTeam.getJSONObject("games").getJSONObject("played").getInt("all"));
            formattedTeams.put("awayTeamWinPercentage", awayTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getInt("percentage"));
            formattedTeams.put("homeTeamLossPercentage",homeTeam.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getInt("percentage"));
            formattedTeams.put("totalTeamGoals", homeTeam.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));


            formatted.put(formattedTeams);
        }

        return formatted;
    }
}

