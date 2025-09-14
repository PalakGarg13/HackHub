package com.example.hackathon.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "scores")
public class Score {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scoreId;

    @ManyToOne(optional = false)
    private Project project;

    @ManyToOne(optional = false)
    private User judge;

    private int innovation;
    private int design;
    private int impact;
    private int tech;
    private int totalScore;

    // Getters/Setters
    public Long getScoreId() { return scoreId; }
    public void setScoreId(Long scoreId) { this.scoreId = scoreId; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public User getJudge() { return judge; }
    public void setJudge(User judge) { this.judge = judge; }
    public int getInnovation() { return innovation; }
    public void setInnovation(int innovation) { this.innovation = innovation; }
    public int getDesign() { return design; }
    public void setDesign(int design) { this.design = design; }
    public int getImpact() { return impact; }
    public void setImpact(int impact) { this.impact = impact; }
    public int getTech() { return tech; }
    public void setTech(int tech) { this.tech = tech; }
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }
}
