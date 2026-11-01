package com.solaces_rest_gql.post;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.solaces_rest_gql.user.User;


public interface PostRepository extends CrudRepository<Post, Long> {
    @Query(value = "select p from Post p where p.user = :user order by p.id")
    Iterable<Post> findByUser(User user);
}
