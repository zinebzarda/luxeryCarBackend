package com.rideLuxury.luxuryCars.brandVideo;

import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.brands.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandVideoService {

    private final BrandRepository brandRepository;
    private final BrandVideoMapper mapper;
    private final BrandVideoRepository brandVideoRepository;

    public BrandVideoDTO addVideoToBrand(Long brandId, BrandVideoDTO dto) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        BrandVideo video = mapper.toEntity(dto);
        brand.getVideos().add(video);

        // Sauvegarde le brand (avec cascade persist sur video)
        Brand savedBrand = brandRepository.save(brand);

        // 🔥 Récupérer la dernière vidéo insérée (celle avec l'ID généré)
        BrandVideo savedVideo = savedBrand.getVideos()
                .stream()
                .reduce((first, second) -> second) // prend le dernier élément
                .orElseThrow(() -> new RuntimeException("Error saving video"));

        return mapper.toDto(savedVideo);
    }

    public List<BrandVideoDTO> getVideosByBrandId(Long brandId) {
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        return brand.getVideos()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }


    public BrandVideoDTO getBrandVideo(Long videoId) {
        BrandVideo video = brandVideoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Brand video not found with id: " + videoId));
        return mapper.toDto(video);
    }
}
