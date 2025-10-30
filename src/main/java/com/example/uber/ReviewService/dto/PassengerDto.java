package com.example.uber.ReviewService.dto;
import com.example.uber.ReviewService.entity.Booking;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PassengerDto {
    private String passengerReviewContent;
    private Long passengerReviewRating;
    private String passengerName;
    private ArrayList<Long> bookingIds;
}
