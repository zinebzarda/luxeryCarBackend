package com.rideLuxury.luxuryCars.brandImage;

import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.brands.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class BrandImageService {

    private final BrandRepository brandRepository; // ✅ inject BrandRepository
    private final BrandImageMapper mapper;

    public BrandImageDTO addImageToBrand(Long brandId, BrandImageDTO dto) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        BrandImage image = mapper.toEntity(dto);

        // ✅ associate image with brand
        brand.getImages().add(image);

        // ✅ saving the brand also saves image (cascade)
        brandRepository.save(brand);

        return mapper.toDto(image);
    }
}