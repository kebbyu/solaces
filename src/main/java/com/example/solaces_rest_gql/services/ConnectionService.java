package com.example.solaces_rest_gql.services;

import org.springframework.stereotype.Service;

import com.example.solaces_rest_gql.entities.Connection;
import com.example.solaces_rest_gql.entities.User;
import com.example.solaces_rest_gql.repositories.ConnectionRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ConnectionService {
    private final ConnectionRepository connectionRepository;
    
    //Fetch connection
    public Iterable<Connection> fetchConnectionByUser(User user) {
        return connectionRepository.findByUser(user);
    }

    public Iterable<Connection> fetchConnectionByFollowing(Long followingId) {
        return connectionRepository.findByFollowingId(followingId);
    }

    //Add connection
    public void addConnection(User user, Long followingId) {
        var existingConnection = connectionRepository.findByUserAndFollowingId(user, followingId);
        if (existingConnection == null) {
            var connection = Connection.builder()
                .user(user)
                .followingId(followingId)
                .mutual(false)
                .build();
            connectionRepository.save(connection);
        } else {
            throw new RuntimeException("Connection already exists");
        }
        
    }
    
    //Remove connection
    @Transactional
    public void removeConnection(User user, Long followingId) {
        var existingConnection = connectionRepository.findByUserAndFollowingId(user, followingId);
        if (existingConnection != null) {
            connectionRepository.deleteByUserAndFollowingId(user, followingId);
        } else {
            throw new RuntimeException("Connection not found");
        }
    }
}
