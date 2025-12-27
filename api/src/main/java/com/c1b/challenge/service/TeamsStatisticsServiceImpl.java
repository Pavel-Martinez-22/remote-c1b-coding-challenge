package com.c1b.challenge.service;
import com.c1b.challenge.struct.Country;
import com.c1b.challenge.struct.Team;
import com.c1b.challenge.struct.Statistics;
import com.c1b.challenge.struct.TeamStatistics;

import java.util.List;
import java.util.ArrayList;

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
    public List<TeamStatistics> getTeamsStatisticsList(int season, int opponent) throws Exception {

      
        ResponseEntity<String> responseVegasKnights =  makeVegasKnightsRequest(season);
        ResponseEntity<String> responseOpponent = makeOpponentRequest(season, opponent);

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
    
    
    private ResponseEntity<String> makeOpponentRequest(int season, int opponent) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=" + season + "&team=" + opponent, HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    

    private List<TeamStatistics> formatStatistics(JSONObject toFormatVegas, JSONObject toFormatOpponent) {

        List<TeamStatistics> teams = new ArrayList<>();

        //Build Vegas Golden Knights TeamStatistics
        Team vegasTeam = new Team(
            toFormatVegas.getJSONObject("team").getString("name"),
            toFormatVegas.getJSONObject("team").getString("logo")
        );

        Country vegasCountry = new Country(
            toFormatVegas.getJSONObject("country").getString("name"),
            toFormatVegas.getJSONObject("country").getString("flag")
        );

        Statistics vegasStatistics = new Statistics(
            toFormatVegas.getJSONObject("games").getJSONObject("played").getInt("all"),
            toFormatVegas.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"),
            toFormatVegas.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"),
            toFormatVegas.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all")
        );

        TeamStatistics vegasTeamStatistics = new TeamStatistics(vegasTeam, vegasCountry, vegasStatistics);
        teams.add(vegasTeamStatistics);

        //Build Opponent TeamStatistics
        Team opponentTeam = new Team(
            toFormatOpponent.getJSONObject("team").getString("name"),
            toFormatOpponent.getJSONObject("team").getString("logo")
        );

        Country opponentCountry = new Country(
            toFormatOpponent.getJSONObject("country").getString("name"),
            toFormatOpponent.getJSONObject("country").getString("flag")
        );

        Statistics opponentStatistics = new Statistics(
            toFormatOpponent.getJSONObject("games").getJSONObject("played").getInt("all"),
            toFormatOpponent.getJSONObject("games").getJSONObject("wins").getJSONObject("all").getString("percentage"),
            toFormatOpponent.getJSONObject("games").getJSONObject("loses").getJSONObject("all").getString("percentage"),
            toFormatOpponent.getJSONObject("goals").getJSONObject("for").getJSONObject("total").getInt("all")
        );

        TeamStatistics opponentTeamStatistics = new TeamStatistics(opponentTeam, opponentCountry, opponentStatistics);
        teams.add(opponentTeamStatistics);

        return teams;
    }
}

