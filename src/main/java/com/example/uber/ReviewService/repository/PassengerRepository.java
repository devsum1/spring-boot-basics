package com.example.uber.ReviewService.repository;

import com.example.uber.ReviewService.entity.Passenger;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    Optional<Passenger> getPassengerById(Long id);

    Page<Passenger> findAll(Pageable pageable);

}

