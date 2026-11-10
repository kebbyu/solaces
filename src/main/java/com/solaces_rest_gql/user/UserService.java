package com.solaces_rest_gql.user;

import java.util.List;

import com.solaces_rest_gql.user.dtos.ChangePasswordRequest;
import com.solaces_rest_gql.user.dtos.CreateUserRequest;
import com.solaces_rest_gql.user.dtos.UpdateUserRequest;
import com.solaces_rest_gql.user.dtos.UserDto;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserPasswordMismatchException;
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
        return userRepository.findAll(Sort.by(sort))
            .stream()
            .map(userMapper::toDto)
            .toList();
    }

    public UserDto fetchUserById(Long id) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        return userMapper.toDto(user);
    }

    /* Update Operations */
    public void updateAvatar() {}

    @Transactional
    public UserDto updateUser(Long id, UpdateUserRequest request) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userMapper.update(request, user);
        userRepository.save(user);
        return userMapper.toDto(user);
    }
//
//    @Transactional
//    public void updateBio(String bio, Long id) {
//        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
//        user.setBio(bio);
//        userRepository.save(user);
//    }
//
//    @Transactional
//    public void updateUsername(String username, Long id) {
//        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
//        user.setUsername(username);
//        userRepository.save(user);
//    }

    @Transactional
    public void updatePassword(Long id, ChangePasswordRequest request) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        if (!user.getPassword().equals(request.getOldPassword())) {
            throw new UserPasswordMismatchException();
        }
        user.setPassword(request.getNewPassword());
        userRepository.save(user);
    }

    public UserDto addUser(CreateUserRequest request) {
        var user = userMapper.toEntity(request);
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    /* Remove Operations */
    public void deleteUser(Long id) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }
}
