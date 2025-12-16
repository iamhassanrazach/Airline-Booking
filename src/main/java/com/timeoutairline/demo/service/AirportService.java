package com.timeoutairline.demo.service;

import com.timeoutairline.demo.model.Airport;
import com.timeoutairline.demo.repository.AirportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AirportService {
    private final AirportRepository repository;

    public List<Airport> findAll() {
        return repository.findAll();
    }

    public Airport findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Airport save(Airport airport) {
        return repository.save(airport);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}