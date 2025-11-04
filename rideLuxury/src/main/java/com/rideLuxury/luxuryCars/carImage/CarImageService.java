package com.rideLuxury.luxuryCars.carImage;

import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarImageService {

    private final CarRepository carRepository; // ✅ add this
    private final CarImageMapper mapper;

    public CarImageDTO addImageToCar(Long carId, CarImageDTO dto) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        CarImage image = mapper.toEntity(dto);

        // ✅ attach image to car
        car.getImages().add(image);

        // ✅ saving car cascades images
        carRepository.save(car);

        return mapper.toDto(image);
    }

    public List<CarImageDTO> getImagesByCar(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        return car.getImages()
                .stream()
                .map(mapper::toDto)
                .toList();
    }
}