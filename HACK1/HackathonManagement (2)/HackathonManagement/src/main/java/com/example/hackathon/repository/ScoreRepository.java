package com.example.hackathon.repository;

import com.example.hackathon.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {
    List<Score> findByProject_ProjectId(Long projectId);
    List<Score> findByProject_Hackathon_HackathonId(Long hackathonId);
}
