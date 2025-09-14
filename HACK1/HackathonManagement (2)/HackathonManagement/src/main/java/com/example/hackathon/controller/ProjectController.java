package com.example.hackathon.controller;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.hackathon.dto.ProjectDtos;
import com.example.hackathon.entity.Project;
import com.example.hackathon.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service){ this.service = service; }

    @PostMapping
    public Project submit(@RequestBody ProjectDtos.SubmitProject dto){
        return service.submit(dto);
    }
    @PreAuthorize("hasAnyRole('JUDGE')")
    @GetMapping("/hackathon/{hackathonId}")
    public List<Project> byHackathon(@PathVariable Long hackathonId){
        return service.findByHackathon(hackathonId);
    }
}
