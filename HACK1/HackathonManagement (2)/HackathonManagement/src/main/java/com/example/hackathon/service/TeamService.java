//package com.example.hackathon.service;
//
//import com.example.hackathon.dto.TeamDtos;
//import com.example.hackathon.entity.Hackathon;
//import com.example.hackathon.entity.Team;
//import com.example.hackathon.entity.User;
//import com.example.hackathon.repository.HackathonRepository;
//import com.example.hackathon.repository.TeamRepository;
//import com.example.hackathon.repository.UserRepository;
////import lombok.RequiredArgsConstructor
//import org.springframework.stereotype.Service;
//
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//
//@Service
////@RequiredArgsConstructor
//public class TeamService {
//    private final TeamRepository teamRepo;
//    private final HackathonRepository hackathonRepo;
//    private final UserRepository userRepo;
//
//    public TeamService(TeamRepository teamRepo, HackathonRepository hackathonRepo, UserRepository userRepo) {
//        this.teamRepo = teamRepo;
//        this.hackathonRepo = hackathonRepo;
//        this.userRepo = userRepo;
//    }
//
//    public Team create(TeamDtos.CreateTeam dto){
//        Hackathon h = hackathonRepo.findById(dto.hackathonId).orElseThrow();
//        User leader = userRepo.findById(dto.leaderId).orElseThrow();
//        Team t = new Team();
//        t.setTeamName(dto.teamName);
//        t.setHackathon(h);
//        t.setLeader(leader);
//
//        Set<User> members = new HashSet<>();
//        if (dto.memberIds != null) {
//            for(Long id : dto.memberIds){
//                userRepo.findById(id).ifPresent(members::add);
//            }
//        }
//        members.add(leader); // include leader as member
//        t.setMembers(members);
//        return teamRepo.save(t);
//    }
//
//    public List<Team> listByHackathon(Long hackathonId){ return teamRepo.findByHackathon_HackathonId(hackathonId); }
//}



//    public Team create(TeamDtos.CreateTeam dto) {
//        // 1. Find hackathon
//        Hackathon hackathon = hackathonRepo.findById(dto.getHackathonId())
//                .orElseThrow(() -> new RuntimeException("Hackathon not found"));
//
//        // 2. Find leader
//        User leader = userRepo.findByEmail(dto.getLeaderEmail())
//                .orElseThrow(() -> new RuntimeException("Leader not found: " + dto.getLeaderEmail()));
//
//        // 3. Resolve other members
//        Set<User> members = new HashSet<>();
//        if (dto.getMemberEmails() != null) {
//            for (String email : dto.getMemberEmails()) {
//                User user = userRepo.findByEmail(email)
//                        .orElseThrow(() -> new RuntimeException("User not found: " + email));
//                members.add(user);
//            }
//        }
//
//        // 4. Add leader to members
//        members.add(leader);
//
//        // 5. Create team
//        Team team = new Team();
//        team.setTeamName(dto.getName());
//        team.setHackathon(hackathon);
//        team.setLeader(leader);
//        team.setMembers(members);
//
//        // 6. Save and return
//        return teamRepo.save(team);
//    }
//
//    public List<Team> listByHackathon(Long hackathonId) {
//        return teamRepo.findByHackathon_HackathonId(hackathonId);
//    }
//}
package com.example.hackathon.service;

import com.example.hackathon.dto.TeamDtos;
import com.example.hackathon.entity.Hackathon;
import com.example.hackathon.entity.Team;
import com.example.hackathon.entity.User;
import com.example.hackathon.repository.HackathonRepository;
import com.example.hackathon.repository.TeamRepository;
import com.example.hackathon.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TeamService {

    private final TeamRepository teamRepo;
    private final HackathonRepository hackathonRepo;
    private final UserRepository userRepo;

    public TeamService(TeamRepository teamRepo, HackathonRepository hackathonRepo, UserRepository userRepo) {
        this.teamRepo = teamRepo;
        this.hackathonRepo = hackathonRepo;
        this.userRepo = userRepo;
    }


    public Team create(TeamDtos.CreateTeam dto) {
        Hackathon h = hackathonRepo.findById(dto.getHackathonId())
                .orElseThrow(() -> new RuntimeException("Hackathon not found"));

        User leader = userRepo.findByEmail(dto.getLeaderEmail())
                .orElseThrow(() -> new RuntimeException("Leader not found"));

        Team t = new Team();
        t.setTeamName(dto.getName());
        t.setHackathon(h);
        t.setLeader(leader);

        Set<User> members = new HashSet<>();
        if (dto.getMemberEmails() != null) {
            for (String email : dto.getMemberEmails()) {
                userRepo.findByEmail(email).ifPresent(members::add);
            }
        }

        // include leader as a member
        members.add(leader);

        t.setMembers(members);
        return teamRepo.save(t);
    }
    public List<Team> listByHackathon(Long hackathonId) {
        return teamRepo.findByHackathon_HackathonId(hackathonId);
    }
}
