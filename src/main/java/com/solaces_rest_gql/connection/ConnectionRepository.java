package com.solaces_rest_gql.connection;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ConnectionRepository extends JpaRepository<Connection, Long> {
    List<Connection> findByFollowerId(Long followerId);
    List<Connection> findByFollowingId(Long followingId);
    Connection findByFollowerIdAndFollowingId(Long followerId, Long followingId);
    void deleteByFollowerIdAndFollowingId(Long followingId, Long followerId);
}
