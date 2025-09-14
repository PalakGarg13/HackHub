package com.example.hackathon.repository;

import com.example.hackathon.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByHackathon_HackathonId(Long hackathonId);
}
