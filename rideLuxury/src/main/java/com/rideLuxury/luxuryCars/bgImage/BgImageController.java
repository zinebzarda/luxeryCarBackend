package com.rideLuxury.luxuryCars.bgImage;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bg-images")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BgImageController {

    private final BgImageService service;

    // ✅ Add new background image for a car + color
    @PostMapping("/car/{carId}/color/{colorId}")
    public BgImageDTO addBgImage(
            @PathVariable Long carId,
            @PathVariable Long colorId,
            @RequestBody BgImageDTO dto
    ) {
        return service.addBgImage(carId, colorId, dto);
    }

    // ✅ Get image for specific car + color
    @GetMapping("/car/{carId}/color/{colorId}")
    public BgImageDTO getBgImageByCarAndColor(
            @PathVariable Long carId,
            @PathVariable Long colorId
    ) {
        return service.getBgImageByCarAndColor(carId, colorId);
    }

    // ✅ Get all images for car
    @GetMapping("/car/{carId}")
    public List<BgImageDTO> getBgImagesByCar(@PathVariable Long carId) {
        return service.getBgImagesByCar(carId);
    }

    // ✅ Get all images for color
    @GetMapping("/color/{colorId}")
    public List<BgImageDTO> getBgImagesByColor(@PathVariable Long colorId) {
        return service.getBgImagesByColor(colorId);
    }

    // ✅ Update
    @PutMapping("/{id}")
    public BgImageDTO updateBgImage(@PathVariable Long id, @RequestBody BgImageDTO dto) {
        return service.updateBgImage(id, dto);
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public void deleteBgImage(@PathVariable Long id) {
        service.deleteBgImage(id);
    }
}
