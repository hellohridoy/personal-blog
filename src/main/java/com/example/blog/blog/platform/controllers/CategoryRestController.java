package com.example.blog.blog.platform.controllers;

import com.example.blog.blog.platform.dto.CategoryCreateDTO;
import com.example.blog.blog.platform.dto.CategoryDTO;
import com.example.blog.blog.platform.entity.Category;
import com.example.blog.blog.platform.mapper.CategoryMapper;
import com.example.blog.blog.platform.repository.CategoryRepository;
import com.example.blog.blog.platform.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class CategoryRestController {
    
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;
    
    @GetMapping("/api/v1/blog-platform/category/category-infos")
    public ResponseEntity<List<CategoryDTO>> listCategory() {
        List<CategoryDTO> categoryDTOS = categoryService.listCategory()
                .stream().map(categoryMapper ::toDto)
                .toList();
        return ResponseEntity.ok(categoryDTOS);
    }

    @PostMapping("/api/v1/blog-platform/category/category-infos")
    public ResponseEntity<CategoryCreateDTO> createCategory(
            @RequestBody CategoryCreateDTO categoryDTO) {

        // Convert DTO to Entity
        Category category = categoryMapper.toEntity(categoryDTO);

        // Save Entity
        Category savedCategory = categoryService.createCategory(category);

        // Convert Entity back to DTO for response
        CategoryCreateDTO savedCategoryDTO = modelMapper.map(savedCategory, CategoryCreateDTO.class);

        return new ResponseEntity<>(savedCategoryDTO, HttpStatus.CREATED);
    }


}
