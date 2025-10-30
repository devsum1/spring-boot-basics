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
public class Passenger extends BaseEntity{
    @Column()
    private String passengerReviewContent;

    @Column()
    private Integer passengerReviewRating;

    @Column(nullable = false)
    private String passengerName;

    @OneToMany(mappedBy = "passenger")
    private List<Booking> passengerBookings = new ArrayList<>();
}




