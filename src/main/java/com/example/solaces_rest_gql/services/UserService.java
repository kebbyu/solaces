package com.example.solaces_rest_gql.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.solaces_rest_gql.entities.User;
import com.example.solaces_rest_gql.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;

    /* Fetch Operations */
    public Iterable<User> fetchAllUsers() {
        return userRepository.findAll();
    }

    public User fetchUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    /* Update Operations */
    public void updateAvatar() {}

    @Transactional
    public void updateBio(String bio, Long id) {
        var user = userRepository.findById(id).orElseThrow();
        user.setBio(bio);
        userRepository.save(user);
    }

    @Transactional
    public void updateUsername(String username, Long id) {
        var user = userRepository.findById(id).orElseThrow();
        user.setUsername(username);
        userRepository.save(user);
    }

    @Transactional
    public void updatePassword(String password, Long id) {
        var user = userRepository.findById(id).orElseThrow();
        user.setPassword(password);
        userRepository.save(user);
    }

    public void addUser(String username, String password) {
        var user = User.builder()
            .username(username)
            .password(password)
            .timeCreated(LocalDateTime.now().toString())
            .build();
        userRepository.save(user);
    }

    /* Remove Operations */
    public void deleteUser(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        userRepository.delete(user);
    }
}
