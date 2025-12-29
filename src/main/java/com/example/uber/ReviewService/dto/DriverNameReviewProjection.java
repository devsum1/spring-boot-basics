package com.example.uber.ReviewService.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DriverNameReviewProjection {
    private String name;
    private String review;
}
