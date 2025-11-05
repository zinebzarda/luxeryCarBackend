package com.rideLuxury.luxuryCars.brandImage;

import org.springframework.stereotype.Component;

@Component
public class BrandImageMapper {

    public BrandImage toEntity(BrandImageDTO dto) {
        if (dto == null) return null;
        BrandImage image = new BrandImage();
        image.setId(dto.getId());
        image.setImageUrl(dto.getImageUrl());
        image.setAltText(dto.getAltText());
        image.setBrandId(dto.getBrandId());
        return image;
    }

    public BrandImageDTO toDto(BrandImage entity) {
        if (entity == null) return null;
        BrandImageDTO dto = new BrandImageDTO();
        dto.setId(entity.getId());
        dto.setImageUrl(entity.getImageUrl());
        dto.setAltText(entity.getAltText());
        dto.setBrandId(entity.getBrandId());
        return dto;
    }
}
