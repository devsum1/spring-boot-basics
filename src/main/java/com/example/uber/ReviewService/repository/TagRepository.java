package com.example.uber.ReviewService.repository;

import com.example.uber.ReviewService.entity.Tag;
import com.example.uber.ReviewService.enums.TagEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
    Optional<Tag> findByTag(TagEnum tagEnum);
}


