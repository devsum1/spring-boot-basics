package com.example.uber.ReviewService;

import com.example.uber.ReviewService.dto.DriverNameAndMobileDto;
import com.example.uber.ReviewService.dto.DriverNameReviewProjection;
import com.example.uber.ReviewService.dto.projection.DriverNameAndMobileProjection;
import com.example.uber.ReviewService.entity.Driver;
import com.example.uber.ReviewService.repository.DriverRepository;
import com.example.uber.ReviewService.repository.TagRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = ReviewServiceApplication.class)
class ReviewServiceApplicationTests {
    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private TagRepository tagRepository;

    @Test
    void testDriverName() {
        Driver driver = driverRepository.findByDriverName("Mike Johnson");
        System.out.println(driver.toString());
    }

    @Test
    void testDriverAndMobileNameUniqueness() {
        Driver driver1 = Driver.builder()
                .driverName("Alex")
                .driverMobileNum("9999999999")
                .build();
        Driver driver2 = Driver.builder()
                .driverName("Alex")
                .driverMobileNum("9999999999")
                .build();

        driverRepository.save(driver1);
        driverRepository.save(driver2);

    }

    @Test
    void testDriverNameWithRatingIndex() {
        Driver d = driverRepository.findByDriverNameAndDriverReviewRating("John Doe", 5);
        System.out.println(d);
    }

    // interface projection
    @Test
    void testDriverWithInterfaceProjection() {
        List<DriverNameAndMobileProjection> allDriverResults = driverRepository.findAllBy();

        for (DriverNameAndMobileProjection driverResult : allDriverResults) {
            System.out.println(driverResult.toString());
        }
    }

    // class based projection
    @Test
    void testDriverWithClassProjection() {
        List<DriverNameReviewProjection> allDriverResults = driverRepository.findAllByName("John Smith");

        for (DriverNameReviewProjection driverResult : allDriverResults) {
            System.out.println(driverResult.toString());
        }
    }

}
