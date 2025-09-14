package com.example.hackathon.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "hackathons")
public class Hackathon {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hackathonId;
    private String title;
    private String theme;
    private LocalDate startDate;
    private LocalDate endDate;
    private String prize;
    @Lob
    private String rules;

    // Getters/Setters
    public Long getHackathonId() { return hackathonId; }
    public void setHackathonId(Long hackathonId) { this.hackathonId = hackathonId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getPrize() { return prize; }
    public void setPrize(String prize) { this.prize = prize; }
    public String getRules() { return rules; }
    public void setRules(String rules) { this.rules = rules; }
}
