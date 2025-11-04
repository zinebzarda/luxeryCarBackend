package com.rideLuxury.luxuryCars.carImage;

import org.springframework.stereotype.Component;

@Component
public class CarImageMapper {

    public CarImage toEntity(CarImageDTO dto) {
        if (dto == null) return null;
        CarImage img = new CarImage();
        img.setId(dto.getId());
        img.setImageUrl(dto.getImageUrl());
        img.setAltText(dto.getAltText());
        return img;
    }

    public CarImageDTO toDto(CarImage entity) {
        if (entity == null) return null;
        CarImageDTO dto = new CarImageDTO();
        dto.setId(entity.getId());
        dto.setImageUrl(entity.getImageUrl());
        dto.setAltText(entity.getAltText());
        return dto;
    }
}