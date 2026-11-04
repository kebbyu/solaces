package com.solaces_rest_gql.connection;

import org.springframework.stereotype.Service;

import com.solaces_rest_gql.user.User;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Service
public class ConnectionService {
    private final ConnectionRepository connectionRepository;
    
    //Fetch connection
    public List<Connection> fetchConnectionsByUser(User follower) {
        return connectionRepository.findByFollowerId(follower.getId());
    }

    public List<Connection> fetchConnectionByFollowing(User following) {
        return connectionRepository.findByFollowingId(following.getId());
    }

    //Add connection
    public void addConnection(User follower, User following) {
        var existingConnection = connectionRepository.findByFollowerId(follower.getId());
        if (existingConnection == null) {
            var connection = Connection.builder()
                .follower(follower)
                .following(following)
                .build();
            connectionRepository.save(connection);
        } else {
            throw new RuntimeException("Connection already exists");
        }
        
    }
    
    //Remove connection
    @Transactional
    public void removeConnection(User follower, User following) {
        var existingConnection = connectionRepository.findByFollowerId(follower.getId());
        if (existingConnection != null) {
            connectionRepository.deleteByFollowerIdAndFollowingId(follower.getId(), following.getId());
        } else {
            throw new RuntimeException("Connection not found");
        }
    }
}
