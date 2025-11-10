package com.rideLuxury.luxuryCars.bgImage;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BgImageDTO {
    private Long id;
    private String imageUrl;
    private Long carId;
    private Long colorId;
}
