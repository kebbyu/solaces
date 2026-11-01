package com.solaces_rest_gql.song;

import org.springframework.data.repository.CrudRepository;

import com.solaces_rest_gql.user.User;

public interface SongRepository extends CrudRepository<Song, Long>{
    Iterable<Song> findByName(String name);
    Iterable<Song> findByUser(User user);
}
