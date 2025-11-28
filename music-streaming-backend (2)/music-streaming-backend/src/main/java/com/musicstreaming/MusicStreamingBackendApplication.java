package com.musicstreaming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.musicstreaming.model")
@EnableJpaRepositories("com.musicstreaming.repository")
public class MusicStreamingBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(MusicStreamingBackendApplication.class, args);
    }
}