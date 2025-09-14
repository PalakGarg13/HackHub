package com.example.hackathon.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.hackathon.dto.HackathonDtos;
import com.example.hackathon.entity.Hackathon;
import com.example.hackathon.entity.User;
import com.example.hackathon.service.HackathonService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/hackathons")
public class HackathonController {
    private final HackathonService service;
    public HackathonController(HackathonService service){ this.service = service; }

    @PreAuthorize("hasRole('ORGANIZER')")
    @PostMapping
    public Hackathon create(@RequestBody HackathonDtos.CreateHackathon dto){
        return service.create(dto);
    }

    @GetMapping
    public List<Hackathon> list(){ return service.list(); }

    @GetMapping("/{id}")
    public Hackathon get(@PathVariable Long id){ return service.get(id); }

    @PreAuthorize("hasRole('ORGANIZER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
