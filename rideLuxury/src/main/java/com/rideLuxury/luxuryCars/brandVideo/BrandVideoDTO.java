package com.rideLuxury.luxuryCars.brandVideo;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandVideoDTO {
    private Long id;
    private String title;
    private String videoUrl;
}