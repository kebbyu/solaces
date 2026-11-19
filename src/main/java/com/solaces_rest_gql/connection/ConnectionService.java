package com.solaces_rest_gql.connection;

import com.solaces_rest_gql.connection.dtos.ConnectionDto;
import com.solaces_rest_gql.connection.dtos.ConnectionUserDto;
import com.solaces_rest_gql.connection.dtos.CreateConnectionRequest;
import com.solaces_rest_gql.connection.dtos.DeleteConnectionRequest;
import com.solaces_rest_gql.connection.exceptions.ConnectionExistsException;
import com.solaces_rest_gql.connection.exceptions.ConnectionNotFoundException;
import com.solaces_rest_gql.user.UserRepository;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;

import com.solaces_rest_gql.user.User;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class ConnectionService {
    private final ConnectionRepository connectionRepository;
    private final UserRepository userRepository;
    private final ConnectionMapper connectionMapper;

    //Fetch connection
    public List<ConnectionDto> fetchConnectionsByFollower(Long followerId) {
        return connectionRepository.findByFollowerId(followerId)
            .stream()
            .map(connectionMapper::toDto)
            .toList();
    }

    public List<ConnectionDto> fetchConnectionsByFollowing(Long followingId) {
        return connectionRepository.findByFollowingId(followingId)
            .stream()
            .map(connectionMapper::toDto)
            .toList();
    }

    //Add connection
    @Transactional
    public ConnectionDto addConnection(CreateConnectionRequest request) {
        var connection = connectionRepository.findByFollowerIdAndFollowingId(request.getFollowerId(), request.getFollowingId());
        if (connection != null) {
            throw new ConnectionExistsException();
        }

        User follower = userRepository.findById(request.getFollowerId()).orElseThrow(UserNotFoundException::new);
        User following = userRepository.findById(request.getFollowingId()).orElseThrow(UserNotFoundException::new);
        var connectionNew = Connection.builder()
                .follower(follower)
                .following(following)
                .createdAt(LocalDateTime.now())
                .build();
        connectionRepository.save(connectionNew);

        return connectionMapper.toDto(connectionNew);
    }
    
    //Remove connection
    @Transactional
    public void removeConnection(Long id) {
        var connection = connectionRepository.findById(id).orElseThrow(ConnectionNotFoundException::new);
        connectionRepository.deleteById(connection.getId());
    }
}
