package com.example.uber.ReviewService.dto;

import com.example.uber.ReviewService.entity.Driver;
import com.example.uber.ReviewService.entity.Passenger;
import com.example.uber.ReviewService.entity.Review;
import com.example.uber.ReviewService.enums.BookingStatus;
import com.example.uber.ReviewService.enums.TagEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {

    // have to define the relationship with Passenger and Driver entities
    private String passengerReview; // review defined by driver for passenger
    private String bookingReviewContent;
    private Long bookingReviewRating;
    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double totalDistance;
    private Long driverId;
    private ArrayList<Long> passengerIds;
    private ArrayList<TagEnum> tags;
}
