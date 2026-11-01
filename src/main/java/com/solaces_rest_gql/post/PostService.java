package com.solaces_rest_gql.post;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.solaces_rest_gql.user.User;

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
