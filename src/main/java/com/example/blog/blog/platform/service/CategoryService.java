package com.example.blog.blog.platform.service;

import com.example.blog.blog.platform.entity.Category;

import java.util.List;

public interface CategoryService {   
    
    List<Category> listCategory();

    Category createCategory(Category category);

    void deleteCategory(Category category);
}
