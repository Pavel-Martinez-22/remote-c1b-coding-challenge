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
    public JSONArray getTeamsStatistics(int season, int opponentTeamId) throws Exception {

      
        ResponseEntity<String> responseVegasKnights =  makeVegasKnightsRequest(season);
        ResponseEntity<String> responseOpponent = makeOpponentRequest(season, opponentTeamId);

        JSONObject responseJsonVegasKnights = new JSONObject(responseVegasKnights.getBody());
        int resultsVegasKnights = responseJsonVegasKnights.getInt("results");

         JSONObject responseJsonOpponent = new JSONObject(responseOpponent.getBody());
        int resultsOpponent= responseJsonOpponent.getInt("results");

        if (responseVegasKnights.getStatusCode().is2xxSuccessful() && resultsVegasKnights != 0 && responseOpponent.getStatusCode().is2xxSuccessful() && resultsOpponent!= 0) {
            return formatStatistics(responseJsonVegasKnights.getJSONObject("response"), responseJsonOpponent.getJSONObject("response"));
        }

        throw new Exception(responseVegasKnights.getBody());
    }

    private ResponseEntity<String> makeVegasKnightsRequest(int season) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=" + season + "&team=702", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }
    
    
    private ResponseEntity<String> makeOpponentRequest(int season, int opponentTeamId) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=" + season + "&team=" + opponentTeamId, HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    

    private JSONArray formatStatistics(JSONObject toFormatVegasKnights, JSONObject toFormatOpponent) {
        JSONArray formatted = new JSONArray();
        JSONObject VegasKnights = toFormatVegasKnights;
        JSONObject Opponent = toFormatOpponent;
        JSONObject formattedTeams = new JSONObject();

        //VegasKnights details
        formattedTeams.put("VegasKnights", VegasKnights.getJSONObject("team").getString("name"));
        formattedTeams.put("VegasKnightsLogo", VegasKnights.getJSONObject("team").getString("logo"));
        formattedTeams.put("VegasKnightsCountry",VegasKnights.getJSONObject("country").getString("name"));
        formattedTeams.put("VegasKnightsCountryFlag",VegasKnights.getJSONObject("country").getString("flag"));
        formattedTeams.put("VegasKnightsTotalGames",VegasKnights.getJSONObject("games").getJSONObject("played").getInt("all"));
        formattedTeams.put("VegasKnightsWinPercentage",VegasKnights.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"));
        formattedTeams.put("VegasKnightsLossPercentage",VegasKnights.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"));
        formattedTeams.put("homeTotalTeamGoals", VegasKnights.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));
        
        //Opponent details
        formattedTeams.put("Opponent", Opponent.getJSONObject("team").getString("name"));
        formattedTeams.put("OpponentLogo", Opponent.getJSONObject("team").getString("logo"));
        formattedTeams.put("OpponentCountry", Opponent.getJSONObject("country").getString("name"));
        formattedTeams.put("OpponentCountryFlag", Opponent.getJSONObject("country").getString("flag"));
        formattedTeams.put("OpponentTotalGames", Opponent.getJSONObject("games").getJSONObject("played").getInt("all"));
        formattedTeams.put("OpponentWinPercentage", Opponent.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"));
        formattedTeams.put("OpponentLossPercentage", Opponent.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"));
        formattedTeams.put("awayTotalTeamGoals", Opponent.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all"));


        formatted.put(formattedTeams);

        return formatted;
    }
}

