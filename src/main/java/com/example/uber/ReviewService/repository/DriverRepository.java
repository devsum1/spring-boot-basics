package com.example.uber.ReviewService.repository;

import com.example.uber.ReviewService.dto.DriverNameReviewProjection;
import com.example.uber.ReviewService.dto.projection.DriverNameAndMobileProjection;
import com.example.uber.ReviewService.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    // Custom query method to find a driver by name and review rating
    Driver findByDriverNameAndDriverReviewRating(String driverName, Integer reviewRating);

    Driver getDriverById(Long id);

    Driver findByDriverName(String name);

    // Spring Data JPA automatically generates query for interface-based projection
    // Method name follows convention: findAll + Projection interface name
    // Returns only driverName and driverMobileNum fields
    List<DriverNameAndMobileProjection> findAllBy();

    @Query("""
            SELECT new com.example.uber.ReviewService.dto.DriverNameReviewProjection(
                d.driverName,
                d.driverReviewContent
            )
            FROM Driver d
            WHERE d.driverName = :name
            """)
    List<DriverNameReviewProjection> findAllByName(@Param("name") String name);

}
