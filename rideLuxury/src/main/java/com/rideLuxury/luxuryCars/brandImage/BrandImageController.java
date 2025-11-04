package com.rideLuxury.luxuryCars.brandImage;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/brands/{brandId}/images")
@RequiredArgsConstructor
public class BrandImageController {

    private final BrandImageService service;

    @PostMapping
    public BrandImageDTO addImageToBrand(
            @PathVariable Long brandId,
            @RequestBody BrandImageDTO dto
    ) {
        return service.addImageToBrand(brandId, dto);
    }
}