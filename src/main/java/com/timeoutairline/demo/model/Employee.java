package com.timeoutairline.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Employee {
    @Id
    private Long idEmployee;

    private String numEmp;
    private String profession;
    private String title;

    @OneToOne
    @MapsId
    @JoinColumn(name = "idEmployee")
    private User user;
}