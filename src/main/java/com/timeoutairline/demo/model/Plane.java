package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Plane {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPlane;

    private String brand;
    private String model;
    private Integer manufacturingYear;
}