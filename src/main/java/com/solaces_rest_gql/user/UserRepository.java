package com.solaces_rest_gql.user;

import java.util.List;
import java.util.Optional;

import lombok.NonNull;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByEmail(String email);

    @EntityGraph(value = "User.posts", type = EntityGraph.EntityGraphType.FETCH)
    @NonNull List<User> findAll();

    User findByEmail(String email);
}
