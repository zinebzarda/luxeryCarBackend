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
    private final CarImageRepository carImageRepository;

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

    public CarImageDTO getImageById(Long imageId) {
        CarImage image = carImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Car image not found"));
        return mapper.toDto(image);
    }

    public CarImageDTO updateImage(Long imageId, CarImageDTO dto) {
        CarImage existingImage = carImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Car image not found"));

        existingImage.setImageUrl(dto.getImageUrl());
        existingImage.setAltText(dto.getAltText());

        CarImage updatedImage = carImageRepository.save(existingImage);
        return mapper.toDto(updatedImage);
    }
}