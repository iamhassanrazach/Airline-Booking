package com.timeoutairline.demo.controller;

import com.timeoutairline.demo.model.Booking;
import com.timeoutairline.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService service;

    @PostMapping
    public Booking book(
            @RequestParam String lastname,
            @RequestParam String firstname,
            @RequestParam String passportNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthdate,
            @RequestParam String flightNumber,
            @RequestParam String typeOfSeat) {

        return service.bookFlight(lastname, firstname, passportNumber, birthdate, flightNumber, typeOfSeat);
    }
}