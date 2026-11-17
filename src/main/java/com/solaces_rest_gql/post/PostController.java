package com.solaces_rest_gql.post;

import com.solaces_rest_gql.post.dtos.CreatePostRequest;
import com.solaces_rest_gql.post.dtos.PostDto;
import com.solaces_rest_gql.post.dtos.UpdatePostRequest;
import com.solaces_rest_gql.post.exceptions.PostNotFoundException;
import com.solaces_rest_gql.user.exceptions.UserNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/posts")
@Tag(name = "Posts")
public class PostController {
    private final PostService postService;

    @GetMapping()
    @Operation(summary = "Gets all posts by users.")
    public ResponseEntity<List<PostDto>> getPostsByUsers(@RequestParam(name = "users", defaultValue = "") List<Long> userIds) {
        var posts = postService.fetchPosts("createdAt", userIds);
        return ResponseEntity.ok(posts);
    }

    @PostMapping
    public ResponseEntity<PostDto> createPost(
        @Valid @RequestBody CreatePostRequest request,
        UriComponentsBuilder uriBuilder
    ) {
        try {
            var postDto = postService.addPost(request);
            var uri = uriBuilder.path("/api/v1/posts/{id}").buildAndExpand(postDto.getId()).toUri();
            return ResponseEntity.created(uri).body(postDto);
        }
        catch (UserNotFoundException exception) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable(name = "id") Long id, @RequestBody UpdatePostRequest request) {
        try {
            PostDto updatedPost = postService.updatePost(id, request);
            return ResponseEntity.ok(updatedPost);
        }
        catch (PostNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        try {
            postService.deletePost(id);
            return ResponseEntity.noContent().build();
        }
        catch (PostNotFoundException exception) {
            return ResponseEntity.notFound().build();
        }
    }
}
