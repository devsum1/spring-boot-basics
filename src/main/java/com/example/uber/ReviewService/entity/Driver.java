package com.example.uber.ReviewService.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver extends BaseEntity{
    @Column()
    private String driverReviewContent;

    @Column()
    private Integer driverReviewRating;


    @Column(nullable = false)
    private String driverName;

    @OneToMany(mappedBy = "driver")
    private List<Booking> driverBookings = new ArrayList<>();
}




