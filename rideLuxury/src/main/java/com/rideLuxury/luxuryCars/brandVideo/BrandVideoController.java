package com.rideLuxury.luxuryCars.brandVideo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/brands/{brandId}/videos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")

public class BrandVideoController {

    private final BrandVideoService service;

    @PostMapping
    public BrandVideoDTO addVideoToBrand(
            @PathVariable Long brandId,
            @RequestBody BrandVideoDTO dto
    ) {
        return service.addVideoToBrand(brandId, dto);
    }

    @GetMapping()
    public List<BrandVideoDTO> getVideosByBrandId(@PathVariable Long brandId) {
        return service.getVideosByBrandId(brandId);
    }

    @GetMapping("/{videoId}")
    public BrandVideoDTO getBrandVideo(@PathVariable Long videoId) {
        return service.getBrandVideo(videoId);
    }

}