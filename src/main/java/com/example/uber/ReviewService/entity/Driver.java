package com.example.uber.ReviewService.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@ToString
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_driver_name_mobile",
                        columnNames = {"driverName", "driverMobileNum"}
                )
        },
        indexes = {
                @Index(name = "idx_driver_name_rating", columnList = "driverName,driverReviewRating")
        }
)
public class Driver extends BaseEntity {
    @Column()
    private String driverReviewContent;

    @Column()
    private Integer driverReviewRating;

    @Column(nullable = false)
    private String driverName;

    @Column(nullable = false, length = 10)
    private String driverMobileNum;

    @ToString.Exclude
    @OneToMany(mappedBy = "driver")
    private List<Booking> driverBookings = new ArrayList<>();

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
