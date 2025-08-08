package com.example.blog.blog.platform.repository;

import com.example.blog.blog.platform.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TagRepository extends JpaRepository<Tag, UUID> {
}
