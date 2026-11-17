package com.solaces_rest_gql.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.solaces_rest_gql.user.User;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface PostRepository extends JpaRepository<Post, Long> {
    @Query(value = "select p from Post p where p.user = :user order by p.createdAt")
    List<Post> findByUser(User user);

    @Query(value = "select p from Post p where p.user.id in :userId order by p.createdAt")
    List<Post> findByUsers(@Param("userId") List<Long> userIds);
}
