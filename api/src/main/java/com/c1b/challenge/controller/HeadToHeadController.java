package com.c1b.challenge.controller;
import com.c1b.challenge.struct.Game;

import java.util.List;
import org.springframework.http.ResponseEntity;


public interface HeadToHeadController {
    ResponseEntity<List<Game>> getList(int season, int opponent) throws Exception;
}
