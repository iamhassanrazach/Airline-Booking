package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Flight {
    @Id
    private String flightNumber;

    private String departureCity;
    private String arrivalCity;
    private LocalDateTime departureHour;
    private LocalDateTime arrivalHour;

    @ManyToOne
    private Airport departureAirport;

    @ManyToOne
    private Airport arrivalAirport;

    @ManyToOne
    private Plane idPlane;

    private Integer numberOfSeat;
    private Double firstClassSeatPrice;
    private Double premiumSeatPrice;
    private Double businessClassPrice;
    private Double economicsClassPrice;

    private int availableFirst = 10;
    private int availablePremium = 20;
    private int availableBusiness = 40;
    private int availableEconomy = 100;
}