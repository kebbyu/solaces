package com.solaces_rest_gql.user;

import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public record CreateUserPayload(
            @NotNull(message="Missing name")
            String username,
            @NotNull(message="Missing password")
            String password,
            @NotNull(message="Missing email")
            String email
    ) {}

    UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAllUsers(@RequestParam(required = false, defaultValue = "") String sort) {
        if (!Set.of("id", "username", "email", "createdAt").contains(sort)) {
            sort = "id";
        }
        return userService.fetchAllUsers(sort);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        var user = userService.fetchUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);

    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody CreateUserPayload createUserPayload) {
        userService.addUser(createUserPayload.username, createUserPayload.password, createUserPayload.email);
        return new ResponseEntity<>("User added", HttpStatus.OK);
    }
}
