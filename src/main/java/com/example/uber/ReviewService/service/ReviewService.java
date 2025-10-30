package com.example.uber.ReviewService.service;

import com.example.uber.ReviewService.entity.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import com.example.uber.ReviewService.repository.ReviewRepository;
import org.springframework.stereotype.Service;

@Service
public class ReviewService implements CommandLineRunner {
    @Autowired
    private ReviewRepository reviewRepository;
    @Override
    public void run(String... args) throws Exception {
//        System.out.println("ReviewService is running...");
//        Review randomReview = Review.builder()
//                .reviewContent("This is a random review content.")
//                .reviewRating(4)
//                .build();
//        reviewRepository.save(randomReview);
//
//        for(Review review : reviewRepository.findAll()) {
//            System.out.println("Review details:");
//            System.out.println("Review ID: " + review.getId());
//            System.out.println("Content: " + review.getReviewContent());
//            System.out.println("Rating: " + review.getReviewRating());
//            System.out.println("Created At: " + review.getCreatedAt());
//            System.out.println("Updated At: " + review.getUpdatedAt());
//        }

    }
}
