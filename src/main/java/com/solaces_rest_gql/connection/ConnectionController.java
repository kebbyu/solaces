package com.solaces_rest_gql.connection;

import com.solaces_rest_gql.connection.dtos.ConnectionDto;
import com.solaces_rest_gql.connection.dtos.ConnectionUserDto;
import com.solaces_rest_gql.connection.dtos.CreateConnectionRequest;
import com.solaces_rest_gql.connection.dtos.DeleteConnectionRequest;
import com.solaces_rest_gql.connection.exceptions.ConnectionExistsException;
import com.solaces_rest_gql.connection.exceptions.ConnectionNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/connections")
@Tag(name = "Connections")
public class ConnectionController {
    ConnectionService connectionService;

    @GetMapping
    public ResponseEntity<List<ConnectionDto>> getConnections(
        @RequestParam(name = "follower", required = false) Long followerId,
        @RequestParam(name = "following", required = false) Long followingId
    ) {
        if ((followerId == null && followingId == null) || (followerId != null && followingId != null)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        if (followerId != null) {
            var connectionsDto = connectionService.fetchConnectionsByFollower(followerId);
            return ResponseEntity.ok(connectionsDto);
        }
        var connectionsDto = connectionService.fetchConnectionsByFollowing(followingId);
        return ResponseEntity.ok(connectionsDto);
    }

    @PostMapping
    public ResponseEntity<ConnectionDto> createConnection(@Valid @RequestBody CreateConnectionRequest request, UriComponentsBuilder uriBuilder) {
        try {
            var connectionDto = connectionService.addConnection(request);
            var uri = uriBuilder.path("/api/v1/connections/{id}").buildAndExpand(connectionDto.getId()).toUri();
            return ResponseEntity.created(uri).body(connectionDto);
        }
        catch (ConnectionExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConnection(@Valid @PathVariable Long id) {
        try {
            connectionService.removeConnection(id);
            return ResponseEntity.noContent().build();
        } catch (ConnectionNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
