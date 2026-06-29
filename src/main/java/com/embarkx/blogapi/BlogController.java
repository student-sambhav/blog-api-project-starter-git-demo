package com.embarkx.blogapi;

import com.embarkx.blogapi.dto.PostRequest;
import com.embarkx.blogapi.model.Post;
import com.embarkx.blogapi.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/posts")
public class BlogController {

    private final PostService service;

    public BlogController(PostService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Post> createPost(
            @RequestBody PostRequest request) {

        Post post = service.createPost(
                request.getTitle(),
                request.getContent());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(post);
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {

        return ResponseEntity.ok(service.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                service.getPostById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(
            @PathVariable UUID id,
            @RequestBody PostRequest request) {

        return ResponseEntity.ok(
                service.updatePost(
                        id,
                        request.getTitle(),
                        request.getContent()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable UUID id) {

        service.deletePost(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Post>> searchPosts(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                service.searchByTitle(keyword));
    }

}