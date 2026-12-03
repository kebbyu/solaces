package com.solaces_rest_gql.user;

import java.util.List;

import com.solaces_rest_gql.user.dtos.ChangePasswordRequest;
import com.solaces_rest_gql.user.dtos.CreateUserRequest;
import com.solaces_rest_gql.user.dtos.UpdateUserRequest;
import com.solaces_rest_gql.user.dtos.UserDto;
import com.solaces_rest_gql.user.exceptions.UserEmailExistsException;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserPasswordMismatchException;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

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
    @Transactional
    public UserDto updateUser(Long id, UpdateUserRequest request) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userMapper.update(request, user);
        userRepository.save(user);
        return userMapper.toDto(user);
    }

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
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserEmailExistsException();
        }
        var user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    /* Remove Operations */
    public void deleteUser(Long id) {
        var user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userRepository.delete(user);
    }
}
