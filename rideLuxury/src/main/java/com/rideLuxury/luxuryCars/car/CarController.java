package com.rideLuxury.luxuryCars.car;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService service;

    @PostMapping("/createCar")
    public CarDTO add(@RequestBody CarDTO dto) {
        return service.add(dto);
    }

    @GetMapping
    public List<CarDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getCarById/{id}")
    public CarDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ✅ Assign existing color to a car
    @PostMapping("/addColorToCar/{carId}/colors/{colorId}")
    public CarDTO addColorToCar(
            @PathVariable Long carId,
            @PathVariable Long colorId
    ) {
        return service.addColorToCar(carId, colorId);
    }
}
