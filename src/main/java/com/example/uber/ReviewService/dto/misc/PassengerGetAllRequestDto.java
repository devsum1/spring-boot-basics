package com.example.uber.ReviewService.dto.misc;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PassengerGetAllRequestDto {
    private Integer pageNumber;
    private Integer offset;
    private Integer size;
}
