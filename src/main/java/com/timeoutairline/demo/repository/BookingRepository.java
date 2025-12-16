package com.timeoutairline.demo.repository;

import com.timeoutairline.demo.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}