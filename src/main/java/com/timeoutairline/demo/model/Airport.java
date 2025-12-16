package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Airport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAirport;

    private String nameAirport;
    private String countryAirport;
    private String cityAirport;
}