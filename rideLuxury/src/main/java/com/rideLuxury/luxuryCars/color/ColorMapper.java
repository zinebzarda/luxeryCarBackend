package com.rideLuxury.luxuryCars.color;

import org.springframework.stereotype.Component;

@Component
public class ColorMapper {

    public Color toEntity(ColorDTO dto) {
        if (dto == null) return null;
        Color color = new Color();
        color.setId(dto.getId());
        color.setName(dto.getName());
        color.setHexCode(dto.getHexCode());
        return color;
    }

    public ColorDTO toDto(Color entity) {
        if (entity == null) return null;
        ColorDTO dto = new ColorDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setHexCode(entity.getHexCode());
        return dto;
    }
}