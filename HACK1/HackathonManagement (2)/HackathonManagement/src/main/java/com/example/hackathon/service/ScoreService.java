package com.example.hackathon.service;

import com.example.hackathon.dto.ScoreDtos;
import com.example.hackathon.entity.Project;
import com.example.hackathon.entity.Score;
import com.example.hackathon.entity.User;
import com.example.hackathon.repository.ProjectRepository;
import com.example.hackathon.repository.ScoreRepository;
import com.example.hackathon.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ScoreService {
    private final ScoreRepository scoreRepo;
    private final ProjectRepository projectRepo;
    private final UserRepository userRepo;

    public ScoreService(ScoreRepository scoreRepo, ProjectRepository projectRepo, UserRepository userRepo) {
        this.scoreRepo = scoreRepo;
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
    }

    public Score submit(ScoreDtos.SubmitScore dto){
        Project project = projectRepo.findById(dto.projectId).orElseThrow();
        User judge = userRepo.findById(dto.judgeId).orElseThrow();

        Score s = new Score();
        s.setProject(project);
        s.setJudge(judge);
        s.setInnovation(dto.innovation);
        s.setDesign(dto.design);
        s.setImpact(dto.impact);
        s.setTech(dto.tech);
        int total = dto.innovation + dto.design + dto.impact + dto.tech;
        s.setTotalScore(total);
        return scoreRepo.save(s);
    }

    public List<Map<String, Object>> leaderboard(Long hackathonId){
        // Aggregate by team: sum totalScore for each team's project(s)
        List<Score> scores = scoreRepo.findByProject_Hackathon_HackathonId(hackathonId);
        Map<String, Integer> totals = scores.stream().collect(Collectors.groupingBy(
                s -> s.getProject().getTeam().getTeamName(),
                Collectors.summingInt(Score::getTotalScore)
        ));

        return totals.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                .map(e -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("team", e.getKey());
                    map.put("totalScore", e.getValue());
                    return map;
                })
                .collect(Collectors.toList());
    }
}
