package com.example.uber.ReviewService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Review extends BaseEntity {
    @Column(nullable = false)
    private String reviewContent;

    @Column(nullable = false)
    private Integer reviewRating;

    // this can be driverId or passengerId based on who is reviewing
    @Column(nullable = false)
    private  Integer reviewerId;
}
