package com.timeoutairline.demo.service;

import com.timeoutairline.demo.model.Plane;
import com.timeoutairline.demo.repository.PlaneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaneService {
    private final PlaneRepository repository;

    public List<Plane> findAll() {
        return repository.findAll();
    }

    public Plane findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Plane save(Plane plane) {
        return repository.save(plane);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}