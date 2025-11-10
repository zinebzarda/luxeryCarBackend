package com.rideLuxury.luxuryCars.bgImage;

import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarRepository;
import com.rideLuxury.luxuryCars.color.Color;
import com.rideLuxury.luxuryCars.color.ColorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BgImageService {

    private final BgImageRepository repository;
    private final CarRepository carRepository;
    private final ColorRepository colorRepository;
    private final BgImageMapper mapper;

    public BgImageDTO addBgImage(Long carId, Long colorId, BgImageDTO dto) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        Color color = colorRepository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        BgImage bgImage = mapper.toEntity(dto);
        bgImage.setCar(car);
        bgImage.setColor(color);

        BgImage saved = repository.save(bgImage);
        return mapper.toDto(saved);
    }

    public BgImageDTO getBgImageByCarAndColor(Long carId, Long colorId) {
        BgImage bg = repository.findByCarIdAndColorId(carId, colorId);
        if (bg == null)
            throw new RuntimeException("Image not found for this car and color");

        return mapper.toDto(bg);
    }

    public List<BgImageDTO> getBgImagesByCar(Long carId) {
        return repository.findByCarId(carId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<BgImageDTO> getBgImagesByColor(Long colorId) {
        return repository.findByColorId(colorId)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public BgImageDTO updateBgImage(Long id, BgImageDTO dto) {
        BgImage existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Background image not found"));

        existing.setImageUrl(dto.getImageUrl());
        BgImage updated = repository.save(existing);
        return mapper.toDto(updated);
    }

    public void deleteBgImage(Long id) {
        repository.deleteById(id);
    }
}
