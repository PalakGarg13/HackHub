package com.example.hackathon.controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.hackathon.dto.ScoreDtos;
import com.example.hackathon.entity.Score;
import com.example.hackathon.service.ScoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/scores")
public class ScoreController {
    private final ScoreService service;
    public ScoreController(ScoreService service){ this.service = service; }

    @PostMapping
    public Score submit(@RequestBody ScoreDtos.SubmitScore dto){
        return service.submit(dto);
    }

    @GetMapping("/leaderboard/{hackathonId}")
    public List<Map<String, Object>> leaderboard(@PathVariable Long hackathonId){
        return service.leaderboard(hackathonId);
    }
}
