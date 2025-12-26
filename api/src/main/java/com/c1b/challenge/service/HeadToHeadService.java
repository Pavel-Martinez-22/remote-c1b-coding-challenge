package com.c1b.challenge.service;
import com.c1b.challenge.struct.Game;

import java.util.List;

public interface HeadToHeadService {
    
    List<Game> getHeadToHeadList(int season, int opponentTeamId) throws Exception;
}
