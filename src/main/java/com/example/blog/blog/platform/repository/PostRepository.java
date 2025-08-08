package com.example.blog.blog.platform.repository;

import com.example.blog.blog.platform.entity.Post;
import com.example.blog.blog.platform.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {
}
