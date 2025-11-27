package com.rideLuxury.luxuryCars.car;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarDTO {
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
    private String description;
    private Long brandId;
}