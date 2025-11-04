package com.rideLuxury.luxuryCars.color;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColorDTO {
    private Long id;
    private String name;
    private String hexCode;
}