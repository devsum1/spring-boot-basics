package com.example.uber.ReviewService.service;

import com.example.uber.ReviewService.entity.Driver;
import com.example.uber.ReviewService.entity.Review;
import com.example.uber.ReviewService.repository.DriverRepository;
import com.example.uber.ReviewService.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
public class DriverService implements CommandLineRunner {
    @Autowired
    private DriverRepository driverRepository;
    @Override
    public void run(String... args) throws Exception {
//        Driver topRatedDriver = driverRepository.findByDriverNameAndDriverReviewRating("John Doe", 5);
//        System.out.println("DriverService is running...");
//        if(topRatedDriver != null){
//            System.out.println("Top Rated Driver Details:"+ topRatedDriver.getDriverName());
//        }
    }

}
