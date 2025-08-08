package com.example.blog.blog.platform.entity;

import com.example.blog.blog.platform.emumaration.PostStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String postTitle;
    
    @Column(nullable = false,columnDefinition = "TEXT")
    private String postContent;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private PostStatus postStatus;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    @ManyToMany
    @JoinTable(
            name = "post_tag",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
            
    )
    private Set<Tag>tags = new HashSet<>();

    @Column(nullable = false)
    private Integer postReadingTIme;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
