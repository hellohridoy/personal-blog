package com.example.blog.blog.platform.repository;

import com.example.blog.blog.platform.entity.Category;
import com.example.blog.blog.platform.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
    
    @Query("SELECT c FROM Category c LEFT JOIN FETCH c.posts")
    List<Category> findAllWithPostCount();
    
    boolean existsByCategoryNameIgnoreCase(String name);
}
