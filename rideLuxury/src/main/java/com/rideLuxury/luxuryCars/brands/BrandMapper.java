package com.rideLuxury.luxuryCars.brands;


import org.springframework.stereotype.Component;

@Component
public class BrandMapper {

    public Brand toEntity(BrandDTO dto) {
        if (dto == null) return null;
        Brand brand = new Brand();
        brand.setId(dto.getId());
        brand.setName(dto.getName());
        brand.setDescription(dto.getDescription());
        brand.setLogo(dto.getLogo());
        brand.setCoverImage(dto.getCoverImage());
        brand.setSecondVideo(dto.getSecondVideo());
        return brand;
    }

    public BrandDTO toDto(Brand entity) {
        if (entity == null) return null;
        BrandDTO dto = new BrandDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setLogo(entity.getLogo());
        dto.setCoverImage(entity.getCoverImage());
        dto.setSecondVideo(entity.getSecondVideo());
        return dto;
    }
}
