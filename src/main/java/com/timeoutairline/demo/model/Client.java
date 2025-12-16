package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Client {
    @Id
    private Long idClient;

    private String numPassport;

    @OneToOne
    @MapsId
    @JoinColumn(name = "idClient")
    private User user;
}