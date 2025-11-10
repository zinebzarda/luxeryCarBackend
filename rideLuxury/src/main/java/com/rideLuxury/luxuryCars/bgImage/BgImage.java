package com.rideLuxury.luxuryCars.bgImage;

import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.color.Color;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "bg_image")
public class BgImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "car_id")
    private Car car;

    @ManyToOne
    @JoinColumn(name = "color_id")
    private Color color;
}
