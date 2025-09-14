package com.example.hackathon.controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.example.hackathon.dto.TeamDtos;
import com.example.hackathon.entity.Team;
import com.example.hackathon.service.TeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/teams")
public class TeamController {
    private final TeamService service;
    public TeamController(TeamService service){ this.service = service; }

    @PostMapping
    public Team create(@RequestBody TeamDtos.CreateTeam dto){
        return service.create(dto);
    }

    @GetMapping("/hackathon/{hackathonId}")
    public List<Team> list(@PathVariable Long hackathonId){
        return service.listByHackathon(hackathonId);
    }
}
