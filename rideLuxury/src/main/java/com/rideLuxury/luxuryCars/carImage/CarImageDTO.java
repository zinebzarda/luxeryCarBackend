package com.rideLuxury.luxuryCars.carImage;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarImageDTO {
    private Long id;
    private String imageUrl;
    private String altText;
    private Long colorId;
}