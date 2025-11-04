package com.rideLuxury.luxuryCars.color;

import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ColorService {

    private final ColorRepository repository;
    private final CarRepository carRepository;
    private final ColorMapper mapper;

    public ColorDTO addColorToCar(Long carId, ColorDTO dto) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Color color = mapper.toEntity(dto);

        // ✅ Save color first
        Color savedColor = repository.save(color);

        // ✅ Link color to car
        car.getColors().add(savedColor);

        // ✅ Save car to update many-to-many table
        carRepository.save(car);

        return mapper.toDto(savedColor);
    }

    public List<ColorDTO> getColorsByCar(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        return car.getColors()
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}
