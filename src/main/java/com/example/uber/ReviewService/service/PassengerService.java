package com.example.uber.ReviewService.service;

import com.example.uber.ReviewService.dto.PassengerDto;
import com.example.uber.ReviewService.dto.misc.PassengerGetAllRequestDto;
import com.example.uber.ReviewService.entity.Passenger;
import com.example.uber.ReviewService.repository.PassengerRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PassengerService {
    @Autowired
    private PassengerRepository passengerRepository;

    @Autowired
    private ModelMapper modelMapper;

    public PassengerDto createPassenger(PassengerDto passengerDto) {
        Passenger passenger = new Passenger();
        passenger.setPassengerName(passengerDto.getPassengerName());
        passengerRepository.save(passenger);

        return modelMapper.map(passenger, PassengerDto.class);
    }


    public PassengerDto getPassengerById(Long passengerId) {
        Optional<Passenger> passenger = passengerRepository.getPassengerById(passengerId);
        return passenger
                .map((value) -> modelMapper.map(value, PassengerDto.class))
                .orElseThrow(() -> new RuntimeException("Passenger Not Found"));
    }

    public Map<String, Object> getAllPassengers(Integer pageNumber,Integer pageSize) {
        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize
        );
        Page<Passenger> passengers = passengerRepository.findAll(pageable);
        Map<String, Object> response = new HashMap<>();
        response.put("data", passengers.stream().map((passenger ->
                        modelMapper.map(passenger, PassengerDto.class)))
                .collect(Collectors.toList()));
        response.put("currentPage",pageable.getPageNumber());
        response.put("isNextPresent",pageable.next());
        response.put("pageSize",pageable.getPageSize());
        return response;
    }

    public PassengerDto updatePassenger(PassengerDto passengerDto, Long passengerId) {
        Optional<Passenger> existingPassenger = passengerRepository.getPassengerById(passengerId);

        return existingPassenger
                .map((value) -> {
                    Passenger updatedPassenger = modelMapper.map(passengerDto, Passenger.class);
                    Passenger savedPassenger = passengerRepository.save(updatedPassenger);
                    return modelMapper.map(savedPassenger, PassengerDto.class);
                })
                .orElseThrow(() -> new RuntimeException("Passenger Not Found"));

    }

    @Transactional
    public Passenger createUnknownPassenger(){
        Optional<Passenger> firstPassenger = passengerRepository.getPassengerById((long) 1);
        Passenger unknownPassenger = Passenger
                .builder()
                .passengerName("Unknown")
                .passengerReviewContent("Average Feedback")
                .passengerReviewRating((int) (Math.random() * 5))
                .build();
        // since this is in transient state, this will be saved through transactional
        firstPassenger.ifPresent(passenger -> passenger.setPassengerName("Unknow"));
        unknownPassenger.setPassengerName("Unknown 2");
        return unknownPassenger;
    }
}
