package com.solaces_rest_gql.auth;

import com.solaces_rest_gql.auth.dtos.LoginRequest;
import com.solaces_rest_gql.user.User;
import com.solaces_rest_gql.user.UserRepository;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@AllArgsConstructor
@Service
public class JwtService {
    private final JwtConfig jwtConfig;
    private final UserRepository userRepository;

    public Jwt generateAccessToken(String refreshToken) {
        var claims = getClaims(refreshToken);
        var user = userRepository.findById(Long.valueOf(claims.getSubject())).orElseThrow(UserNotFoundException::new);
        return generateToken(user, jwtConfig.getAccessTokenExpiration());
    }

    public Jwt generateAccessToken(LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new UserNotFoundException();
        }
        return generateToken(user, jwtConfig.getAccessTokenExpiration());
    }

    public Jwt generateRefreshToken(Jwt jwt) {
        var userId = jwt.getUserId();
        var user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        return generateToken(user, jwtConfig.getRefreshTokenExpiration());
    }

    public Jwt generateRefreshToken(LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new UserNotFoundException();
        }
        return generateToken(user, jwtConfig.getRefreshTokenExpiration());
    }

    private Jwt generateToken(User user, long tokenExpiration) {
        var claims = Jwts.claims()
                .subject(user.getId().toString())
                .add("email", user.getEmail())
                .add("username", user.getUsername())
                .add("role", user.getRole().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + (1000 * tokenExpiration)))
                .build();
        return new Jwt(claims, jwtConfig.getSecret());
    }

    public Jwt parseToken(String token) {
        try {
            var claims = getClaims(token);
            return new Jwt(claims, jwtConfig.getSecret());
        } catch (JwtException e) {
            return null;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(jwtConfig.getSecret())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
