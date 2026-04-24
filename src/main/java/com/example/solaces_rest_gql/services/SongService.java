package com.example.solaces_rest_gql.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.solaces_rest_gql.entities.Song;
import com.example.solaces_rest_gql.entities.User;
import com.example.solaces_rest_gql.repositories.SongRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class SongService {
    private final SongRepository songRepository;

    //Fetch songs
    public Iterable<Song> fetchAllSongs() {
        return songRepository.findAll();
    }

    public Iterable<Song> fetchSongsByName(String name) {
        return songRepository.findByName(name);
    }

    public Iterable<Song> fetchSongsByUser(User user) {
        return songRepository.findByUser(user);
    }

    //Add song
    public void addSong(String name, String albumName, String cover, Double length, User user) {
        var song = Song.builder()
            .name(name)
            .albumName(albumName)
            .cover(cover)
            .length(length)
            .user(user)
            .timeCreated(LocalDateTime.now().toString())
            .build();
        songRepository.save(song);
    }

    //Delete songs
    public void deleteSong(Long id) {
        var song = songRepository.findById(id).orElseThrow();
        songRepository.delete(song);
    }
}
