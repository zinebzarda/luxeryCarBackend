package com.rideLuxury.luxuryCars.color;


import com.rideLuxury.luxuryCars.car.Car;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "color")
public class Color {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String hexCode;

    // 🔁 Bidirectionnelle : Color ↔ Car
    @ManyToMany(mappedBy = "colors")
    private List<Car> cars = new ArrayList<>();
}