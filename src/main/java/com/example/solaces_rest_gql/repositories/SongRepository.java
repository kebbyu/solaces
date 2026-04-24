package com.example.solaces_rest_gql.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.solaces_rest_gql.entities.Song;
import com.example.solaces_rest_gql.entities.User;

public interface SongRepository extends CrudRepository<Song, Long>{
    Iterable<Song> findByName(String name);
    Iterable<Song> findByUser(User user);
}
