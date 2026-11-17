package com.solaces_rest_gql.user;

import com.solaces_rest_gql.user.dtos.ChangePasswordRequest;
import com.solaces_rest_gql.user.dtos.CreateUserRequest;
import com.solaces_rest_gql.user.dtos.UpdateUserRequest;
import com.solaces_rest_gql.user.dtos.UserDto;
import com.solaces_rest_gql.user.exceptions.UserEmailExistsException;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserPasswordMismatchException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;
import java.util.Set;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users")
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Gets all users in the database.")
    public ResponseEntity<List<UserDto>> getAllUsers(@RequestHeader(required = false, name = "x-auth-token") String authToken, @RequestParam(required = false, defaultValue = "") String sort) {
        if (!Set.of("id", "username", "email", "createdAt").contains(sort)) {
            sort = "id";
        }
        var user = userService.fetchAllUsers(sort);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        try {
            var user = userService.fetchUserById(id);
            return ResponseEntity.ok(user);
        }
        catch (UserNotFoundException e) {
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ResponseEntity<?> createUser(
            @Valid @RequestBody CreateUserRequest request,
            UriComponentsBuilder uriBuilder) {
        try {
            var userDto = userService.addUser(request);
            var uri = uriBuilder.path("/api/v1/users/{id}").buildAndExpand(userDto.getId()).toUri();
            return ResponseEntity.created(uri).body(userDto);
        }
        catch (UserEmailExistsException e) {
            return ResponseEntity.badRequest().body(
                Map.of("email", "Email is already registered"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable(name = "id") Long id, @RequestBody UpdateUserRequest request) {
        try {
            UserDto updatedUser = userService.updateUser(id, request);
            return ResponseEntity.ok(updatedUser);
        }
        catch (UserNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        }
        catch (UserNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/change-password")
    public ResponseEntity<Void> changePassword(
        @PathVariable Long id,
        @RequestBody ChangePasswordRequest request
    ) {
        try {
            userService.updatePassword(id, request);
            return ResponseEntity.noContent().build();
        }
        catch (UserNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
        catch (UserPasswordMismatchException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }
}
