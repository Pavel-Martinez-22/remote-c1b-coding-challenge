package com.c1b.challenge.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import com.c1b.challenge.struct.Game;

public interface HeadToHeadController {
    ResponseEntity<List<Game>> getList(int season, int opponentTeamId) throws Exception;
}
