package com.rideLuxury.luxuryCars.brands;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    public BrandDTO add(BrandDTO dto) {
        Brand brand = brandMapper.toEntity(dto);
        Brand saved = brandRepository.save(brand);
        return brandMapper.toDto(saved);
    }

    public List<BrandDTO> getAll() {
        return brandRepository.findAll()
                .stream()
                .map(brandMapper::toDto)
                .toList();
    }

    // ✅ Méthode simple de recherche
    public List<BrandDTO> search(String keyword) {
        return brandRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(brandMapper::toDto)
                .toList();
    }
    public BrandDTO getById(Long id) {
        return brandRepository.findById(id)
                .map(brandMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Brand not found with id: " + id));
    }


}