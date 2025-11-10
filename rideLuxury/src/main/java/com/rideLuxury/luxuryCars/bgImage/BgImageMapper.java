package com.rideLuxury.luxuryCars.bgImage;

import org.springframework.stereotype.Component;

@Component
public class BgImageMapper {

    public BgImageDTO toDto(BgImage entity) {
        if (entity == null) return null;

        return BgImageDTO.builder()
                .id(entity.getId())
                .imageUrl(entity.getImageUrl())
                .carId(entity.getCar() != null ? entity.getCar().getId() : null)
                .colorId(entity.getColor() != null ? entity.getColor().getId() : null)
                .build();
    }

    public BgImage toEntity(BgImageDTO dto) {
        if (dto == null) return null;

        BgImage bg = new BgImage();
        bg.setId(dto.getId());
        bg.setImageUrl(dto.getImageUrl());
        return bg;
    }
}
