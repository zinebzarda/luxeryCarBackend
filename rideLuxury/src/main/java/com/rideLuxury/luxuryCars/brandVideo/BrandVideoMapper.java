package com.rideLuxury.luxuryCars.brandVideo;

import org.springframework.stereotype.Component;

@Component
public class BrandVideoMapper {

    public BrandVideo toEntity(BrandVideoDTO dto) {
        if (dto == null) return null;
        BrandVideo video = new BrandVideo();
        video.setId(dto.getId());
        video.setTitle(dto.getTitle());
        video.setVideoUrl(dto.getVideoUrl());
        return video;
    }

    public BrandVideoDTO toDto(BrandVideo entity) {
        if (entity == null) return null;
        BrandVideoDTO dto = new BrandVideoDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setVideoUrl(entity.getVideoUrl());
        return dto;
    }
}