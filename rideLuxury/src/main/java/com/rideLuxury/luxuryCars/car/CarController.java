package com.rideLuxury.luxuryCars.car;

import com.rideLuxury.luxuryCars.color.ColorDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CarController {

    private final CarService service;

    @PostMapping("/createCar")
    public CarDTO add(@RequestBody CarDTO dto) {
        return service.add(dto);
    }
    // ✅ Assign existing color to a car
    @PostMapping("/addColorToCar/{carId}/colors/{colorId}")
    public CarDTO addColorToCar(
            @PathVariable Long carId,
            @PathVariable Long colorId
    ) {
        return service.addColorToCar(carId, colorId);
    }
    @GetMapping
    public List<CarDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/getCarById/{id}")
    public CarDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/brand/{brandId}")
    public List<CarDTO> getAllCarsByBrandId(@PathVariable Long brandId) {
        return service.getAllCarsByBrandId(brandId);
    }

    @GetMapping("/search")
    public List<CarDTO> searchCarsByName(@RequestParam String keyword) {
        return service.searchCarsByName(keyword);
    }

    @GetMapping("/type/{type}")
    public List<CarDTO> getCarsByType(@PathVariable String type) {
        return service.getCarsByType(type);
    }

    @GetMapping("/power/{minPower}")
    public List<CarDTO> getCarsByMinPower(@PathVariable int minPower) {
        return service.getCarsByMinPower(minPower);
    }

    @GetMapping("/air-condition")
    public List<CarDTO> getCarsWithAirCondition() {
        return service.getCarsWithAirCondition();
    }

    @GetMapping("/transmission/{transmission}")
    public List<CarDTO> getCarsByTransmission(@PathVariable String transmission) {
        return service.getCarsByTransmission(transmission);
    }

    @PutMapping("/{carId}")
    public CarDTO updateCar(@PathVariable Long carId, @RequestBody CarDTO dto) {
        return service.updateCar(carId, dto);
    }

    @DeleteMapping("/{carId}/colors/{colorId}")
    public CarDTO removeColorFromCar(
            @PathVariable Long carId,
            @PathVariable Long colorId
    ) {
        return service.removeColorFromCar(carId, colorId);
    }

    // Get all colors for a specific car
    @GetMapping("/{carId}/colors")
    public List<ColorDTO> getColorsByCarId(@PathVariable Long carId) {
        return service.getColorsByCarId(carId);
    }

    // Get cars by color
    @GetMapping("/by-color/{colorId}")
    public List<CarDTO> getCarsByColorId(@PathVariable Long colorId) {
        return service.getCarsByColorId(colorId);
    }

    // Get cars with multiple colors
    @GetMapping("/with-multiple-colors")
    public List<CarDTO> getCarsWithMultipleColors() {
        return service.getCarsWithMultipleColors();
    }
}
