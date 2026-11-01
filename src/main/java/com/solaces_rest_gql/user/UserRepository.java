package com.solaces_rest_gql.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.CrudRepository;


public interface UserRepository extends CrudRepository<User, Long> {
    @EntityGraph(attributePaths={"posts", "songs"})
    Optional<User> findById(Long id);
}
