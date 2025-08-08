package com.example.blog.blog.platform.repository;

import com.example.blog.blog.platform.entity.Tag;
import com.example.blog.blog.platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
}
