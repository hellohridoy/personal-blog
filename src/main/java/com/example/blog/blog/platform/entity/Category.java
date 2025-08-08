package com.example.blog.blog.platform.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "categories")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false,unique = true)
    private String categoryName;
    
    @OneToMany(mappedBy = "category")
    private List<Post>posts = new ArrayList<>();

    @Column(nullable = false)
    private LocalDateTime createdAt;

    //this method set the onCreate time on the createAt colum
    //other wise in service when save category then also save the create at time by this
    // category.setCreatedAt(LocalDateTime.now());
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
