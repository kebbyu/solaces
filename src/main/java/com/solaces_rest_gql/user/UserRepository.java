package com.solaces_rest_gql.user;

import java.util.List;
import java.util.Optional;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;


public interface UserRepository extends JpaRepository<User, Long> {
//    @EntityGraph(attributePaths={"posts", "songs", "connections"})
//    Optional<User> findById(Long id);
}
