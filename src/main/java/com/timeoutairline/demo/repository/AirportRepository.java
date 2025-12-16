package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirportRepository extends JpaRepository<Airport, Long> {
}