package com.example.uber.ReviewService.repository;

import com.example.uber.ReviewService.entity.Booking;
import com.example.uber.ReviewService.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

}
