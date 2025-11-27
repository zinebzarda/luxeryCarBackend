package com.rideLuxury.luxuryCars.car;


import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.carImage.CarImage;
import com.rideLuxury.luxuryCars.color.Color;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "car")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    private String name;
    private String type;
    private int power;
    private int maxSpeed;
    private float acceleration;
    private String transmission;
    private int doors;
    private int passengers;
    private String luggage;
    private boolean airCondition;
    private int minAge;
    private String mainImage;
    private String threeDModelUrl;

    @Column(length = 2000)
    private String description;

    //Unidirectionnelle : Car → CarImage
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "car_id")
    private List<CarImage> images = new ArrayList<>();

    //Bidirectionnelle : Car ↔ Color
    @ManyToMany
    @JoinTable(
            name = "car_color",
            joinColumns = @JoinColumn(name = "car_id"),
            inverseJoinColumns = @JoinColumn(name = "color_id")
    )
    private List<Color> colors = new ArrayList<>();


    //Bidirectionnelle avec Brand
    @ManyToOne
    @JoinColumn(name = "brand_id")
    private Brand brand;
}
