package com.rideLuxury.luxuryCars.form;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "form")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Form {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String carModel;
    private String carColor;

    private LocalDate startDate;
    private LocalDate endDate;

    @Column(length = 1000)
    private String message;

    private String name;
    private String country;
    private String phone;
    private String email;

    private boolean acceptedDataProtection;
    private boolean joinCommunity;
}