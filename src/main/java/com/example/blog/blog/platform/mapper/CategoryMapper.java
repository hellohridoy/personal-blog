package com.example.blog.blog.platform.mapper;

import com.example.blog.blog.platform.dto.CategoryCreateDTO;
import com.example.blog.blog.platform.dto.CategoryDTO;
import com.example.blog.blog.platform.emumaration.PostStatus;
import com.example.blog.blog.platform.entity.Category;
import com.example.blog.blog.platform.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    CategoryDTO toDto(Category category);
    
    Category toEntity(CategoryCreateDTO dto);

    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts) {
        if (posts == null || posts.isEmpty()) {
            return 0;
        }
        return posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getPostStatus()))
                .count();
    }
}
