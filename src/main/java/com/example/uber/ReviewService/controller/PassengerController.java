package com.example.uber.ReviewService.controller;

import com.example.uber.ReviewService.dto.PassengerDto;
import com.example.uber.ReviewService.entity.Passenger;
import com.example.uber.ReviewService.service.PassengerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController()
@RequestMapping("/api/v1/passenger")
public class PassengerController {
    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @PostMapping("/create")
    public ResponseEntity<PassengerDto> createPassenger(@RequestBody PassengerDto passengerDto) {
        PassengerDto savedPassenger = this.passengerService.createPassenger(passengerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPassenger);
    }

    @PostMapping("/create/unknown")
    public ResponseEntity<Passenger > createUnknownPassenger() {
        Passenger unknownPassenger = this.passengerService.createUnknownPassenger();
        return ResponseEntity.status(HttpStatus.CREATED).body(unknownPassenger);
    }

    @GetMapping("/all")
    public Map<String, Object> getAllPassenger(
            @RequestParam(defaultValue = "0") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pagseSize
    ) {
        return this.passengerService.getAllPassengers(pageNum, pagseSize);
    }

}
