package com.timeoutairline.demo.controller;

import com.timeoutairline.demo.model.Plane;
import com.timeoutairline.demo.service.PlaneService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planes")
@RequiredArgsConstructor
public class PlaneController {
    private final PlaneService service;

    @GetMapping
    public List<Plane> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Plane getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Plane create(@RequestBody Plane plane) {
        return service.save(plane);
    }

    @PutMapping("/{id}")
    public Plane update(@PathVariable Long id, @RequestBody Plane plane) {
        plane.setIdPlane(id);
        return service.save(plane);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}