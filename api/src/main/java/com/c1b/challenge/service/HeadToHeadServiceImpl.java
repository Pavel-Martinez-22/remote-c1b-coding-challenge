package com.c1b.challenge.service;
import com.c1b.challenge.struct.Score;
import com.c1b.challenge.struct.Team;
import com.c1b.challenge.struct.Game;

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
public class HeadToHeadServiceImpl implements HeadToHeadService {

    private static final String API_URL = "https://v1.hockey.api-sports.io/games/h2h";
    private static final RestTemplate rt = new RestTemplate();

    @Autowired
    private Environment env;

    @Override
    public List<Game> getHeadToHeadList(int season, int opponentTeamId) throws Exception {
        ResponseEntity<String> response = makeRequest(season, opponentTeamId);
        JSONObject responseJson = new JSONObject(response.getBody());
        int results = responseJson.getInt("results");
        if (response.getStatusCode().is2xxSuccessful() && results != 0) {
            return formatGames(responseJson.getJSONArray("response"));
        }

        throw new Exception(response.getBody());
    }

    private ResponseEntity<String> makeRequest(int season, int opponentTeamId) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-apisports-key", apiKey);
        return rt.exchange(API_URL + "?league=57&season=" + season + "&h2h=702-" + opponentTeamId, HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    private List<Game> formatGames(JSONArray toFormat) {

        List<Game> games = new ArrayList<>();

        for (int i = 0; i < toFormat.length(); i++) {

            JSONObject gameJSON = toFormat.getJSONObject(i);

            
            Team homeTeam = new Team(
                gameJSON.getJSONObject("teams").getJSONObject("home").getString("name"),
                gameJSON.getJSONObject("teams").getJSONObject("home").getString("logo")
            );

            Team awayTeam = new Team(
                gameJSON.getJSONObject("teams").getJSONObject("away").getString("name"),
                gameJSON.getJSONObject("teams").getJSONObject("away").getString("logo")
            );

          

            Score score = new Score(
                gameJSON.getJSONObject("scores").getInt("home"),
                gameJSON.getJSONObject("scores").getInt("away")
            );

            Game game = new Game(
                gameJSON.getString("date"),
                homeTeam,
                awayTeam,
                score
            );

            games.add(game);
        }

        return games;
    }
}
