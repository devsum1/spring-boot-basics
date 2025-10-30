package com.example.uber.ReviewService.entity;

import com.example.uber.ReviewService.enums.TagEnum;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tag extends  BaseEntity{

    @Column(nullable = false)
    private TagEnum tag;

    // this should be the entity property name
    @ManyToMany(mappedBy = "bookingTags")
    private List<Booking> bookings;

}
