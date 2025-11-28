package com.musicstreaming.dto;

import java.util.List;

public class PlaylistDTO {
    private Long id;
    private String name;
    private String description;
    private List<SongDTO> songs;
    private Integer songCount;

    // Constructors
    public PlaylistDTO() {}

    public PlaylistDTO(Long id, String name, String description, List<SongDTO> songs) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.songs = songs;
        this.songCount = songs != null ? songs.size() : 0;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<SongDTO> getSongs() { return songs; }
    public void setSongs(List<SongDTO> songs) { 
        this.songs = songs; 
        this.songCount = songs != null ? songs.size() : 0;
    }

    public Integer getSongCount() { return songCount; }
    public void setSongCount(Integer songCount) { this.songCount = songCount; }
}