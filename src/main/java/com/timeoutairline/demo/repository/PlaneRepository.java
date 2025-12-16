package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.Plane;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlaneRepository extends JpaRepository<Plane, Long> {
}