package com.example.hackathon.repository;

import com.example.hackathon.entity.Hackathon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HackathonRepository extends JpaRepository<Hackathon, Long> { }
