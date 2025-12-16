package com.timeoutairline.demo.service;

import com.timeoutairline.demo.model.Flight;
import com.timeoutairline.demo.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {
    private final FlightRepository repository;

    public List<Flight> findAll() {
        return repository.findAll();
    }

    public Flight findById(String id) {
        return repository.findById(id).orElseThrow();
    }

    public Flight save(Flight flight) {
        return repository.save(flight);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}