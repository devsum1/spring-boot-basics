package com.example.uber.ReviewService.entity;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

// BaseEntity serves as a base class for all entities in the application
// It is not meant to be instantiated directly, but rather to be extended by other entity classes
@Getter
@MappedSuperclass // Indicates that this class is a superclass for entity classes and not an entity itself
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true)
    protected Long id;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    protected LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    protected LocalDateTime updatedAt;
}
