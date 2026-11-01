package com.solaces_rest_gql.connection;

import org.springframework.stereotype.Service;

import com.solaces_rest_gql.user.User;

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
