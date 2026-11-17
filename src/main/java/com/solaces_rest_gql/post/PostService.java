package com.solaces_rest_gql.post;

import java.util.List;

import com.solaces_rest_gql.post.dtos.CreatePostRequest;
import com.solaces_rest_gql.post.dtos.PostDto;
import com.solaces_rest_gql.post.dtos.UpdatePostRequest;
import com.solaces_rest_gql.post.exceptions.PostNotFoundException;
import com.solaces_rest_gql.user.User;
import com.solaces_rest_gql.user.UserRepository;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PostService {
    private final PostRepository postRepository;
    private final PostMapper postMapper;
    private final UserRepository userRepository;

    //Fetch post
    public List<PostDto> fetchPosts(String sort, List<Long> userIds) {
        var posts = postRepository.findByUsers(userIds);
        return postMapper.toDto(posts);
    }

    //Add post
    @Transactional
    public PostDto addPost(CreatePostRequest request) {
        Long userId = request.getPostUserDto().getId();
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        Post post = postMapper.toEntity(request);
        post.setUser(user);
        postRepository.save(post);
        return postMapper.toDto(post);
    }

    //Remove post
    public void deletePost(Long id) {
        var post = postRepository.findById(id).orElseThrow(PostNotFoundException::new);
        postRepository.delete(post);
    }
    
    //Update post
    @Transactional
    public PostDto updatePost(Long id, UpdatePostRequest request) {
        var post = postRepository.findById(id).orElseThrow(PostNotFoundException::new);
        post.setBody(request.getBody());
        postRepository.save(post);
        return postMapper.toDto(post);
    }
}
