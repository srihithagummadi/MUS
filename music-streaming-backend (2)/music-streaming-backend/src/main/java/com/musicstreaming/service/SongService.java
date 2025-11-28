package com.musicstreaming.service;

import com.musicstreaming.model.Song;
import com.musicstreaming.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SongService {

    @Autowired
    private SongRepository songRepository;

    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    public Optional<Song> getSongById(Long id) {
        return songRepository.findById(id);
    }

    public Song saveSong(Song song) {
        return songRepository.save(song);
    }

    public void deleteSong(Long id) {
        songRepository.deleteById(id);
    }

    public List<Song> searchSongs(String query) {
        return songRepository.searchSongs(query);
    }

    public List<Song> getPopularSongs() {
        return songRepository.findTop10ByOrderByPlayCountDesc();
    }

    public List<Song> getSongsByArtist(String artist) {
        return songRepository.findByArtistContainingIgnoreCase(artist);
    }

    public List<Song> getSongsByGenre(String genre) {
        return songRepository.findByGenreContainingIgnoreCase(genre);
    }

    public Song incrementPlayCount(Long songId) {
        Optional<Song> songOptional = songRepository.findById(songId);
        if (songOptional.isPresent()) {
            Song song = songOptional.get();
            song.setPlayCount(song.getPlayCount() + 1);
            return songRepository.save(song);
        }
        return null;
    }
}