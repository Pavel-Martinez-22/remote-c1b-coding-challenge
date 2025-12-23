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
public class GamesServiceImpl implements GamesService {

    private static final String API_URL = "https://v1.hockey.api-sports.io/games";
    private static final RestTemplate rt = new RestTemplate();

    @Autowired
    private Environment env;

    @Override
    public JSONArray getGamesList() throws Exception {
        int[] seasons = {2021, 2022, 2023}; 
        JSONArray combined = new JSONArray();

        for (int season : seasons) {
            ResponseEntity<String> response = makeRequest(season);
            JSONObject responseJson = new JSONObject(response.getBody());
            int results = responseJson.getInt("results");

            if (!response.getStatusCode().is2xxSuccessful() || results == 0) { 
                throw new Exception("Season " + season + " request failed: " + response.getBody()); 
            }

            JSONArray formatted = formatGames(responseJson.getJSONArray("response")); 
            for (int i = 0; i < formatted.length(); i++) { 
                combined.put(formatted.getJSONObject(i)); 
            }
        }
        return combined;
    }

    private ResponseEntity<String> makeRequest(int season) {
        HttpHeaders headers = new HttpHeaders();
        String apiKey = env.getProperty("api.key", "");
        headers.add("x-rapidapi-key", apiKey);
        return rt.exchange(API_URL + "?season=" + season + "&team=702", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }

    private JSONArray formatGames(JSONArray toFormat) {
        JSONArray formatted = new JSONArray();

        for (int i = 0; i < toFormat.length(); i++) {
            JSONObject game = toFormat.getJSONObject(i);
            JSONObject formattedGame = new JSONObject();

            formattedGame.put("date", game.getString("date"));
            formattedGame.put("awayTeam", game.getJSONObject("teams").getJSONObject("away").getString("name"));
            formattedGame.put("awayTeamLogo", game.getJSONObject("teams").getJSONObject("away").getString("logo"));
            formattedGame.put("homeTeam", game.getJSONObject("teams").getJSONObject("home").getString("name"));
            formattedGame.put("homeTeamLogo", game.getJSONObject("teams").getJSONObject("home").getString("logo"));
            formattedGame.put("awayScore", game.getJSONObject("scores").getInt("away"));
            formattedGame.put("homeScore", game.getJSONObject("scores").getInt("home"));
            formattedGame.put("season", game.getJSONObject("league").getInt("season"));


            formatted.put(formattedGame);
        }

        return formatted;
    }
}
