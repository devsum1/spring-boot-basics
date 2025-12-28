package com.example.uber.ReviewService.repository;

import com.example.uber.ReviewService.entity.Driver;
import com.example.uber.ReviewService.entity.Passenger;
import com.example.uber.ReviewService.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    // Custom query method to find a driver by name and review rating
    Driver findByDriverNameAndDriverReviewRating(String driverName, Integer reviewRating);

    Driver getDriverById(Long id);

    Driver findByDriverName(String name);
}
