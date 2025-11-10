package com.rideLuxury.luxuryCars.color;

import com.rideLuxury.luxuryCars.bgImage.BgImageDTO;
import com.rideLuxury.luxuryCars.bgImage.BgImageRepository;
import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarDTO;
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
    private final BgImageRepository bgImageRepository;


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

    public List<ColorDTO> getColorsByCarId(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        return car.getColors()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public List<ColorDTO> getAllColors() {
        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ColorDTO getColorById(Long colorId) {
        Color color = repository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));
        return mapper.toDto(color);
    }

    public ColorDTO createColor(ColorDTO dto) {
        Color color = mapper.toEntity(dto);
        Color savedColor = repository.save(color);
        return mapper.toDto(savedColor);
    }

    public ColorDTO updateColor(Long colorId, ColorDTO dto) {
        Color existingColor = repository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        existingColor.setName(dto.getName());
        existingColor.setHexCode(dto.getHexCode());

        Color updatedColor = repository.save(existingColor);
        return mapper.toDto(updatedColor);
    }

    public List<ColorDTO> searchColors(String keyword) {
        return repository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    // Get all cars for a specific color
    public List<CarDTO> getCarsByColor(Long colorId) {
        Color color = repository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        return color.getCars()
                .stream()
                .map(car -> {
                    CarDTO carDTO = new CarDTO();
                    carDTO.setId(car.getId());
                    carDTO.setName(car.getName());
                    carDTO.setType(car.getType());
                    carDTO.setPower(car.getPower());
                    carDTO.setMaxSpeed(car.getMaxSpeed());
                    carDTO.setAcceleration(car.getAcceleration());
                    carDTO.setTransmission(car.getTransmission());
                    carDTO.setDoors(car.getDoors());
                    carDTO.setPassengers(car.getPassengers());
                    carDTO.setLuggage(car.getLuggage());
                    carDTO.setAirCondition(car.isAirCondition());
                    carDTO.setMinAge(car.getMinAge());
                    carDTO.setMainImage(car.getMainImage());
                    carDTO.setDescription(car.getDescription());
                    if (car.getBrand() != null) {
                        carDTO.setBrandId(car.getBrand().getId());
                    }
                    return carDTO;
                })
                .toList();
    }


    /////////////////////////////////////////////////////

    public List<BgImageDTO> getBgImagesForColor(Long colorId) {
        return bgImageRepository.findByColorId(colorId)
                .stream()
                .map(bg -> new BgImageDTO(
                        bg.getId(),
                        bg.getImageUrl(),
                        bg.getCar() != null ? bg.getCar().getId() : null,
                        colorId
                ))
                .toList();
    }
}
