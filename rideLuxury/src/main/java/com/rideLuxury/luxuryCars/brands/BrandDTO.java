package com.rideLuxury.luxuryCars.brands;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandDTO {
    private Long id;
    private String name;
    private String description;
    private String logo;
    private String coverImage;
    private String secondVideo;
}