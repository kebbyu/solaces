package com.solaces_rest_gql.connection;

import org.springframework.data.repository.CrudRepository;

import com.solaces_rest_gql.user.User;


public interface ConnectionRepository extends CrudRepository<Connection, Long> {
    Iterable<Connection> findByUser(User user);
    Iterable<Connection> findByFollowingId(Long followingId);
    Iterable<Connection> findByUserAndFollowingId(User user, Long followingId);
    Iterable<Connection> deleteByUserAndFollowingId(User user, Long followingId);
}
