package com.solaces_rest_gql.auth;

import com.solaces_rest_gql.auth.dtos.JwtResponse;
import com.solaces_rest_gql.auth.dtos.LoginRequest;
import com.solaces_rest_gql.user.UserService;
import com.solaces_rest_gql.user.dtos.UserDto;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(
        @Valid @RequestBody LoginRequest request,
        HttpServletResponse response)
    {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        var refreshToken = jwtService.generateRefreshToken(request);

        var cookie = new Cookie("refreshToken", refreshToken.toString());
        cookie.setHttpOnly(true);
        cookie.setPath("api/v1/auth/refresh");
        cookie.setMaxAge(jwtConfig.getRefreshTokenExpiration()); // 7d
        cookie.setSecure(true);
        response.addCookie(cookie);

        var accessToken = jwtService.generateAccessToken(request);

        return ResponseEntity.ok(new JwtResponse(accessToken.toString()));
    }

@PostMapping("/refresh")
public ResponseEntity<JwtResponse> refresh(
    @CookieValue(value = "refreshToken") String refreshToken
) {
    var jwt = jwtService.parseToken(refreshToken);
    if (jwt == null || jwt.isExpired()) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    var accessToken = jwtService.generateAccessToken(refreshToken);

    return ResponseEntity.ok(new JwtResponse(accessToken.toString()));
}

    @GetMapping("/me")
    public ResponseEntity<UserDto> me() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        var userId = (Long) authentication.getPrincipal();

        var userDto = userService.fetchUserById(userId);

        return ResponseEntity.ok(userDto);
    }
}
