package com.rideLuxury.luxuryCars.carImage;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cars/{carId}/images")
@RequiredArgsConstructor
public class CarImageController {

    private final CarImageService service;

    @PostMapping
    public CarImageDTO addImageToCar(
            @PathVariable Long carId,
            @RequestBody CarImageDTO dto
    ) {
        return service.addImageToCar(carId, dto);
    }

    @GetMapping
    public List<CarImageDTO> getImagesByCar(@PathVariable Long carId) {
        return service.getImagesByCar(carId);
    }
}