package com.rideLuxury.luxuryCars.carImage;


import com.rideLuxury.luxuryCars.color.Color;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "carImage")
public class CarImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;
    private String altText;

    // NOUVEAU: Relation avec Color (optionnelle)
    @ManyToOne
    @JoinColumn(name = "color_id")
    private Color color;

}