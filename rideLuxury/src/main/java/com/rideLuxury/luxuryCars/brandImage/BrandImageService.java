package com.rideLuxury.luxuryCars.brandImage;

import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.brands.BrandRepository;
import com.rideLuxury.luxuryCars.carImage.CarImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class BrandImageService {

    private final BrandRepository brandRepository; // ✅ inject BrandRepository
    private final BrandImageMapper mapper;
    private final BrandImageRepository brandImageRepository;

    public BrandImageDTO addImageToBrand(Long brandId, BrandImageDTO dto) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        List<BrandImage> existingImages = brand.getImages();

        BrandImage image = mapper.toEntity(dto);

        existingImages.add(image);

        brandRepository.save(brand);

        return mapper.toDto(image);
    }

    public List<BrandImageDTO> getBrandImagesByBrandId(Long brandId) {
        return brandImageRepository.findByBrandId(brandId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public BrandImageDTO getBrandImage(Long imageId) {
        BrandImage image = brandImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Brand image not found"));
        return mapper.toDto(image);
    }

    public BrandImageDTO updateImage(Long imageId, BrandImageDTO dto) {
        BrandImage existingImage = brandImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Brand image not found"));

        existingImage.setImageUrl(dto.getImageUrl());
        existingImage.setAltText(dto.getAltText());

        BrandImage updatedImage = brandImageRepository.save(existingImage);
        return mapper.toDto(updatedImage);
    }
}