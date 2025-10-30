package com.example.uber.ReviewService.service;

import com.example.uber.ReviewService.dto.BookingDto;
import com.example.uber.ReviewService.entity.Booking;
import com.example.uber.ReviewService.entity.Driver;
import com.example.uber.ReviewService.entity.Passenger;
import com.example.uber.ReviewService.entity.Tag;
import com.example.uber.ReviewService.enums.BookingStatus;
import com.example.uber.ReviewService.enums.TagEnum;
import com.example.uber.ReviewService.repository.BookingRepository;
import com.example.uber.ReviewService.repository.DriverRepository;
import com.example.uber.ReviewService.repository.PassengerRepository;
import com.example.uber.ReviewService.repository.TagRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private ModelMapper modelMapper;


    public BookingDto createBooking(BookingDto bookingDto) {
        Booking bookingToBeSaved = modelMapper.map(bookingDto, Booking.class);

        // Set default values if not provided
        if (bookingToBeSaved.getBookingStatus() == null) {
            bookingToBeSaved.setBookingStatus(BookingStatus.PENDING);
        }

        if (bookingToBeSaved.getStartTime() == null) {
            bookingToBeSaved.setStartTime(LocalDateTime.now());
        }

        // Handle tags properly - find existing or create new ones
        if (bookingDto.getTags() != null && !bookingDto.getTags().isEmpty()) {
            List<Tag> tags = bookingDto.getTags().stream()
                    .map(this::findOrCreateTag)
                    .collect(Collectors.toList());
            bookingToBeSaved.setBookingTags(tags);
        }

        modelMapper.typeMap(Booking.class, BookingDto.class)
                .addMappings(m -> {
                    ArrayList<Long> passengerIds = bookingDto.getPassengerIds().stream().map(passengerId -> {
                        Passenger passenger = passengerRepository.findById(passengerId)
                                .orElseThrow(() -> new RuntimeException("Passenger not found with id: " + passengerId));
                        return passenger.getId();
                    }).collect(Collectors.toCollection(ArrayList::new));
                    m.map(src -> passengerIds, BookingDto::setPassengerIds);
                });
        Booking savedBooking = bookingRepository.save(bookingToBeSaved);
        return modelMapper.map(savedBooking, BookingDto.class);
    }

    private Tag findOrCreateTag(TagEnum tagEnum) {
        return tagRepository.findByTag(tagEnum)
                .orElseGet(() -> {
                    Tag newTag = new Tag();
                    newTag.setTag(tagEnum);
                    return tagRepository.save(newTag);
                });
    }
}
