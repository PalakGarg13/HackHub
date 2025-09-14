package com.example.hackathon.dto;

import java.time.LocalDate;

public class HackathonDtos {
    public static class CreateHackathon {
        public String title;
        public String theme;
        public LocalDate startDate;
        public LocalDate endDate;
        public String prize;
        public String rules;
    }
}
