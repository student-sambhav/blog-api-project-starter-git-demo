package com.embarkx.blogapi.service;

import com.embarkx.blogapi.model.Post;
import com.embarkx.blogapi.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository repository;

    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    // Test change for Pull Request
    public Post createPost(String title, String content) {

        validate(title, content);

        if (repository.existsByTitle(title)) {
            throw new IllegalArgumentException("Post with title already exists.");
        }

        Post post = Post.builder()
                .title(title)
                .content(content)
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(post);
    }

    public List<Post> getAllPosts() {
        return repository.findAll();
    }

    public Post getPostById(UUID id) {

        String sql = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql1 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql2 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql3 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql4 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql5 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        String sql7 = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found."));
    }

    public Post updatePost(UUID id, String title, String content) {

        validate(title, content);

        Post post = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found."));

        post.setTitle(title);
        post.setContent(content);

        return repository.save(post);
    }

    public void deletePost(UUID id) {

        Post post = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found."));

        repository.delete(post);
    }

    public List<Post> searchByTitle(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        return repository.findByTitleContainingIgnoreCase(keyword);
    }

    private void validate(String title, String content) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required.");
        }

        if (title.length() < 3 || title.length() > 100) {
            throw new IllegalArgumentException(
                    "Title must be between 3 and 100 characters.");
        }

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Content is required.");
        }

        if (content.length() < 50 || content.length() > 5000) {
            throw new IllegalArgumentException(
                    "Content must be between 50 and 5000 characters.");
        }
    }
}