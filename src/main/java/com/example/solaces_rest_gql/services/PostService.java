package com.example.solaces_rest_gql.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.solaces_rest_gql.entities.Post;
import com.example.solaces_rest_gql.entities.User;
import com.example.solaces_rest_gql.repositories.PostRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PostService {
    private final PostRepository postRepository;

    //Fetch post
    public Iterable<Post> fetchAllPosts() {
        return postRepository.findAll();
    }

    public Iterable<Post> fetchUserPosts(User user) {
        return postRepository.findByUser(user);
    }

    //Add post
    public void addPost(String body, User user) {
        var post = Post.builder()
            .body(body)
            .user(user)
            .timeCreated(LocalDateTime.now().toString())
            .build();
        
        postRepository.save(post);
    }

    //Remove post
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
    
    //Update post
    @Transactional
    public void updatePost(String body, Long postId) {
        var post = postRepository.findById(postId).orElseThrow();
        post.setBody(body);
        postRepository.save(post);
    }
}
