package com.timeoutairline.demo.controller;

import com.timeoutairline.demo.model.Airport;
import com.timeoutairline.demo.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airports")
@RequiredArgsConstructor
public class AirportController {
    private final AirportService service;

    @GetMapping
    public List<Airport> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Airport getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Airport create(@RequestBody Airport airport) {
        return service.save(airport);
    }

    @PutMapping("/{id}")
    public Airport update(@PathVariable Long id, @RequestBody Airport airport) {
        airport.setIdAirport(id);
        return service.save(airport);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
