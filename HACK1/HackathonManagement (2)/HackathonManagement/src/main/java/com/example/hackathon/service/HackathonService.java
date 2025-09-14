package com.example.hackathon.service;

import com.example.hackathon.dto.HackathonDtos;
import com.example.hackathon.entity.Hackathon;
import com.example.hackathon.repository.HackathonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HackathonService {
    private final HackathonRepository repo;
    public HackathonService(HackathonRepository repo){ this.repo = repo; }

    public Hackathon create(HackathonDtos.CreateHackathon dto){
        Hackathon h = new Hackathon();
        h.setTitle(dto.title);
        h.setTheme(dto.theme);
        h.setStartDate(dto.startDate);
        h.setEndDate(dto.endDate);
        h.setPrize(dto.prize);
        h.setRules(dto.rules);
        return repo.save(h);
    }

    public List<Hackathon> list(){ return repo.findAll(); }
    public Hackathon get(Long id){ return repo.findById(id).orElseThrow(); }
    public void delete(Long id){ repo.deleteById(id); }
}
