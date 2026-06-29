package com.embarkx.blogapi.repository;

import com.embarkx.blogapi.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {

    List<Post> findByTitleContainingIgnoreCase(String keyword);

    boolean existsByTitle(String title);

    Optional<Post> findByTitle(String title);

}