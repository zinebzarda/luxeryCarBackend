package com.rideLuxury.luxuryCars.carImage;

import org.springframework.stereotype.Component;

@Component
public class CarImageMapper {

    public CarImageDTO toDTO(CarImage carImage) {
        if (carImage == null) {
            return null;
        }

        return CarImageDTO.builder()
                .id(carImage.getId())
                .imageUrl(carImage.getImageUrl())
                .altText(carImage.getAltText())
                .colorId(carImage.getColor() != null ? carImage.getColor().getId() : null)
                .build();
    }

    public CarImage toEntity(CarImageDTO dto) {
        if (dto == null) {
            return null;
        }

        return CarImage.builder()
                .id(dto.getId())
                .imageUrl(dto.getImageUrl())
                .altText(dto.getAltText())
                .build();
    }
}