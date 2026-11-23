package com.solaces_rest_gql.global;

import com.solaces_rest_gql.connection.exceptions.ConnectionExistsException;
import com.solaces_rest_gql.connection.exceptions.ConnectionNotFoundException;
import com.solaces_rest_gql.post.exceptions.PostNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserEmailExistsException;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserPasswordMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException e) {
        var errors = new HashMap<String, String>();
        e.getBindingResult().getFieldErrors().forEach((error) -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Void> handleUserNotFoundException() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(UserEmailExistsException.class)
    public ResponseEntity<?> handleUserEmailExistsException() {
        return ResponseEntity.badRequest().body(
                Map.of("email", "Email is already registered"));
    }

    @ExceptionHandler(UserPasswordMismatchException.class)
    public ResponseEntity<Void> handleUserPasswordMismatchException() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<Void> handlePostNotFoundException() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(ConnectionExistsException.class)
    public ResponseEntity<Void> handleConnectionExistsException() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    @ExceptionHandler(ConnectionNotFoundException.class)
    public ResponseEntity<Void> handleConnectionNotFoundException() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Void> handleBadCredentialsExceptions() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
