package com.example.hackathon.dto;

import java.util.List;


public class TeamDtos {
    //    public static class CreateTeam {
//        public String teamName;
//        public Long hackathonId;
//        public String leaderEmail;
//        public List<String> memberEmails;
//    }
    public static class CreateTeam {
        private String name;
        private Long hackathonId;
        private String leaderEmail;
        private List<String> memberEmails;

        public String getName() { return name; }
        public Long getHackathonId() { return hackathonId; }
        public String getLeaderEmail() { return leaderEmail; }
        public List<String> getMemberEmails() { return memberEmails; }

        public void setName(String name) { this.name = name; }
        public void setHackathonId(Long hackathonId) { this.hackathonId = hackathonId; }
        public void setLeaderEmail(String leaderEmail) { this.leaderEmail = leaderEmail; }
        public void setMemberEmails(List<String> memberEmails) { this.memberEmails = memberEmails; }
    }

}
