package com.rideLuxury.luxuryCars.brands;


import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.brandVideo.BrandVideo;
import com.rideLuxury.luxuryCars.brandImage.BrandImage;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "brand")
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    private String logo;
    private String coverImage;
    private String secondVideo;

    //  Unidirectionnelle : Brand → BrandVideo
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "brand_id")
    private List<BrandVideo> videos = new ArrayList<>();

    //  Unidirectionnelle : Brand → BrandImage
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "brand_id")
    private List<BrandImage> images = new ArrayList<>();

    //  Bidirectionnelle : Brand ↔ Car
    @OneToMany(mappedBy = "brand", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Car> cars = new ArrayList<>();
}