package com.example.solaces_rest_gql.repositories;

import org.springframework.data.repository.CrudRepository;

import com.example.solaces_rest_gql.entities.Connection;
import com.example.solaces_rest_gql.entities.User;


public interface ConnectionRepository extends CrudRepository<Connection, Long> {
    Iterable<Connection> findByUser(User user);
    Iterable<Connection> findByFollowingId(Long followingId);
    Iterable<Connection> findByUserAndFollowingId(User user, Long followingId);
    Iterable<Connection> deleteByUserAndFollowingId(User user, Long followingId);
}
