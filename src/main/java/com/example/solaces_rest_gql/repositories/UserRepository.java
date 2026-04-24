package com.example.solaces_rest_gql.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;

import com.example.solaces_rest_gql.entities.User;


public interface UserRepository extends CrudRepository<User, Long> {
    @EntityGraph(attributePaths={"posts", "songs"})
    Optional<User> findById(Long id);
}
