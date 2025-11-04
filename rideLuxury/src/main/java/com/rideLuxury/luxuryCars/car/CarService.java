package com.rideLuxury.luxuryCars.car;

import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.brands.BrandRepository;
import com.rideLuxury.luxuryCars.color.Color;
import com.rideLuxury.luxuryCars.color.ColorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final BrandRepository brandRepository;
    private final ColorRepository colorRepository;
    private final CarMapper carMapper;

    public CarDTO add(CarDTO dto) {
        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        Car car = carMapper.toEntity(dto, brand, null);
        Car saved = carRepository.save(car);
        return carMapper.toDto(saved);
    }

    public List<CarDTO> getAll() {
        return carRepository.findAll()
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public CarDTO getById(Long id) {
        return carRepository.findById(id)
                .map(carMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + id));
    }

    // ✅ Assign existing color to a car
    public CarDTO addColorToCar(Long carId, Long colorId) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Color color = colorRepository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        if (!car.getColors().contains(color)) {
            car.getColors().add(color);
            carRepository.save(car);
        }

        return carMapper.toDto(car);
    }
}
