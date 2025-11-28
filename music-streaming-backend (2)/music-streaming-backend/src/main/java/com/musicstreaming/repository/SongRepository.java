package com.musicstreaming.repository;

import com.musicstreaming.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    
    List<Song> findByTitleContainingIgnoreCase(String title);
    
    List<Song> findByArtistContainingIgnoreCase(String artist);
    
    List<Song> findByAlbumContainingIgnoreCase(String album);
    
    List<Song> findByGenreContainingIgnoreCase(String genre);
    
    @Query("SELECT s FROM Song s WHERE LOWER(s.title) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.artist) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(s.album) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Song> searchSongs(@Param("query") String query);
    
    List<Song> findByOrderByPlayCountDesc();
    
    List<Song> findTop10ByOrderByPlayCountDesc();
}