package com.rideLuxury.luxuryCars.brandImage;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandImageDTO {
    private Long id;
    private String imageUrl;
    private String altText;
    private Long brandId;
}