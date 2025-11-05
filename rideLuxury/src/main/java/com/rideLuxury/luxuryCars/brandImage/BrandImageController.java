package com.rideLuxury.luxuryCars.brandImage;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/brands/{brandId}/images")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BrandImageController {

    private final BrandImageService service;

    @PostMapping("/add")
    public BrandImageDTO addImageToBrand(
            @PathVariable Long brandId,
            @RequestBody BrandImageDTO dto
    ) {
        return service.addImageToBrand(brandId, dto);
    }

    @GetMapping("/all")
    public List<BrandImageDTO> getBrandImagesByBrandId(@PathVariable Long brandId) {
        return service.getBrandImagesByBrandId(brandId);
    }

    @GetMapping("/{imageId}")
    public BrandImageDTO getBrandImage(@PathVariable Long imageId) {
        return service.getBrandImage(imageId);
    }

    @PutMapping("/update/{imageId}")
    public BrandImageDTO updateImage(@PathVariable Long imageId, @RequestBody BrandImageDTO dto) {
        return service.updateImage(imageId, dto);
    }
}