package com.solaces_rest_gql.user;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    /* Fetch Operations */
    public List<UserDto> fetchAllUsers(String sort) {
        if (sort.equalsIgnoreCase("")) {
            return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
        }
        return userRepository.findAll(Sort.by(sort))
            .stream()
            .map(userMapper::toDto)
            .toList();
    }

    public UserDto fetchUserById(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        return userMapper.toDto(user);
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

    public void addUser(String username, String password, String email) {
        var user = User.builder()
            .username(username)
            .password(password)
            .email(email)
            .build();
        userRepository.save(user);
    }

    /* Remove Operations */
    public void deleteUser(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        userRepository.delete(user);
    }
}
