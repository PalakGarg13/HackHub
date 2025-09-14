package com.example.hackathon.service;

import com.example.hackathon.dto.ProjectDtos;
import com.example.hackathon.entity.Hackathon;
import com.example.hackathon.entity.Project;
import com.example.hackathon.entity.Team;
import com.example.hackathon.repository.HackathonRepository;
import com.example.hackathon.repository.ProjectRepository;
import com.example.hackathon.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepo;
    private final TeamRepository teamRepo;
    private final HackathonRepository hackathonRepo;

    public ProjectService(ProjectRepository projectRepo, TeamRepository teamRepo, HackathonRepository hackathonRepo) {
        this.projectRepo = projectRepo;
        this.teamRepo = teamRepo;
        this.hackathonRepo = hackathonRepo;
    }

    public Project submit(ProjectDtos.SubmitProject dto){
        Team team = teamRepo.findById(dto.teamId).orElseThrow();
        Hackathon h = hackathonRepo.findById(dto.hackathonId).orElseThrow();
        Project p = new Project();
        p.setTeam(team);
        p.setHackathon(h);
        p.setTitle(dto.title);
        p.setDescription(dto.description);
        p.setRepoLink(dto.repoLink);
        p.setPptFile(dto.pptFile);
        return projectRepo.save(p);
    }

    public List<Project> findByHackathon(Long hackathonId){ return projectRepo.findByHackathon_HackathonId(hackathonId); }
}

