package com.c1b.challenge.controller;
import com.c1b.challenge.struct.TeamInfo;

import java.util.List;
import org.springframework.http.ResponseEntity;

public interface TeamsController {
    ResponseEntity<List<TeamInfo>> getList(int season) throws Exception;
}
