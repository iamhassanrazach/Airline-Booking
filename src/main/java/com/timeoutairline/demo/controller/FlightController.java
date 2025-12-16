package com.timeoutairline.demo.controller;

import com.timeoutairline.demo.model.Flight;
import com.timeoutairline.demo.service.FlightService;
import com.timeoutairline.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {
    private final FlightService service;
    private final BookingService bookingService;

    @GetMapping
    public List<Flight> getAll() {
        return service.findAll();
    }

    @GetMapping("/{flightNumber}")
    public Flight getById(@PathVariable String flightNumber) {
        return service.findById(flightNumber);
    }

    @PostMapping
    public Flight create(@RequestBody Flight flight) {
        return service.save(flight);
    }

    @PutMapping("/{flightNumber}")
    public Flight update(@PathVariable String flightNumber, @RequestBody Flight flight) {
        flight.setFlightNumber(flightNumber);
        return service.save(flight);
    }

    @DeleteMapping("/{flightNumber}")
    public void delete(@PathVariable String flightNumber) {
        service.delete(flightNumber);
    }

    @GetMapping("/search")
    public List<Flight> search(
            @RequestParam String departureCity,
            @RequestParam String arrivalCity,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate departureDate) {
        return bookingService.searchFlights(departureCity, arrivalCity, departureDate);
    }
}