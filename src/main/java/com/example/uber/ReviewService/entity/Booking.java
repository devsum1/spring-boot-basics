package com.example.uber.ReviewService.entity;
import com.example.uber.ReviewService.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Booking extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "review_id")
    // have to define the relationship with Passenger and Driver entities
    private Review passengerReview; // review defined by driver for passenger

    @Column()
    private String bookingReviewContent;

    @Column()
    private Integer bookingReviewRating;

    @Enumerated(EnumType.STRING) // Specifies that the enum should be stored as a string in the database, by default it would be stored as an ordinal (integer)
    private BookingStatus bookingStatus;

    @Column()
    private LocalDateTime startTime;

    @Column()
    private LocalDateTime endTime;

    @Column()
    private Double totalDistance;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "driver_id")
    private Driver driver;


    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "passenger_id")
    private Passenger passenger;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "booking_tags",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> bookingTags;

}
