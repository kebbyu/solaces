package com.example.solaces_rest_gql.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.solaces_rest_gql.entities.Post;
import com.example.solaces_rest_gql.entities.User;


public interface PostRepository extends CrudRepository<Post, Long> {
    @Query(value = "select p from Post p where p.user = :user order by p.id")
    Iterable<Post> findByUser(User user);
}
