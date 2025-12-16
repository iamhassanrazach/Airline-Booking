package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    @ManyToOne
    private Flight idFlight;

    @ManyToOne
    private Client idClient;

    private String typeOfSeat;
}