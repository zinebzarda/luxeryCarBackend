package com.rideLuxury.luxuryCars.contact;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "contacts")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String subject;

    @Column(length = 2000)
    private String message;

    private LocalDateTime dateSent;

    public Contact() {
        this.dateSent = LocalDateTime.now();
    }
}