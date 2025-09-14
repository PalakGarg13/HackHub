package com.example.hackathon;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class HackathonManagerApplication implements ApplicationRunner {

    public static void main(String[] args) {
        SpringApplication.run(HackathonManagerApplication.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(Desktop.isDesktopSupported()){
            Desktop.getDesktop().browse(new URI("http://localhost:8080/index.html"));
        }
    }
}
