package com.rideLuxury.luxuryCars.color;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars/{carId}/colors")
@RequiredArgsConstructor
public class ColorController {

    private final ColorService service;

    @PostMapping
    public ColorDTO addColorToCar(
            @PathVariable Long carId,
            @RequestBody ColorDTO dto
    ) {
        return service.addColorToCar(carId, dto);
    }

    @GetMapping
    public List<ColorDTO> getColorsByCar(@PathVariable Long carId) {
        return service.getColorsByCar(carId);
    }
}
