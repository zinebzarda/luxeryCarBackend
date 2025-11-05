package com.rideLuxury.luxuryCars.color;


import com.rideLuxury.luxuryCars.car.CarDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ColorController {

    private final ColorService service;

    //Get all colors
    @GetMapping
    public List<ColorDTO> getAllColors() {
        return service.getAllColors();
    }

    // Get color by ID
    @GetMapping("/{colorId}")
    public ColorDTO getColorById(@PathVariable Long colorId) {
        return service.getColorById(colorId);
    }

    // Create new color
    @PostMapping("/create")
    public ColorDTO createColor(@RequestBody ColorDTO dto) {
        return service.createColor(dto);
    }

    // Update color
    @PutMapping("/update/{colorId}")
    public ColorDTO updateColor(@PathVariable Long colorId, @RequestBody ColorDTO dto) {
        return service.updateColor(colorId, dto);
    }

    // Search colors by name
    @GetMapping("/search")
    public List<ColorDTO> searchColors(@RequestParam String keyword) {
        return service.searchColors(keyword);
    }

    // Get all cars for a specific color
    @GetMapping("/{colorId}/cars")
    public List<CarDTO> getCarsByColor(@PathVariable Long colorId) {
        return service.getCarsByColor(colorId);
    }

    // Get colors by car ID
    @GetMapping("/by-car/{carId}")
    public List<ColorDTO> getColorsByCarId(@PathVariable Long carId) {
        return service.getColorsByCarId(carId);
    }

    @PostMapping("/add-to-car/{carId}")
    public ColorDTO addColorToCar(
            @PathVariable Long carId,
            @RequestBody ColorDTO dto
    ) {
        return service.addColorToCar(carId, dto);
    }
}