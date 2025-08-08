package com.example.blog.blog.platform.service;

import com.example.blog.blog.platform.entity.Category;
import com.example.blog.blog.platform.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    
    @Override
    public List<Category> listCategory() {
        List<Category> categories = categoryRepository.findAllWithPostCount();
        return categories;
    }

    @Override
    public Category createCategory(Category category) {
        //If need set from service otherwise set from entity using  onCreate() method
        //category.setCreatedAt(LocalDateTime.now());
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Category category) {
        if (category != null && category.getId() != null) {
            Optional<Category> optionalCategory = categoryRepository.findById(category.getId());
            if (optionalCategory.isPresent()) {
                Category existingCategory = optionalCategory.get();

                // Check if category has related entities (e.g., products)
                if (existingCategory.getId() != null && !existingCategory.getCategoryName().isEmpty()) {
                    throw new IllegalStateException("Cannot delete category with associated products");
                }

                categoryRepository.delete(existingCategory);
            } else {
                throw new EntityNotFoundException("Category with id " + category.getId() + " not found");
            }
        }
    }
}
