package com.rideLuxury.luxuryCars.car;

import com.rideLuxury.luxuryCars.bgImage.BgImageDTO;
import com.rideLuxury.luxuryCars.bgImage.BgImageRepository;
import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.brands.BrandRepository;
import com.rideLuxury.luxuryCars.color.Color;
import com.rideLuxury.luxuryCars.color.ColorDTO;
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
    private BgImageRepository bgImageRepository;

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

    // Assign existing color to a car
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

    public List<CarDTO> getAllCarsByBrandId(Long brandId) {
        List<Car> cars = carRepository.findByBrandId(brandId);
        return cars.stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarDTO> searchCarsByName(String keyword) {
        return carRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarDTO> getCarsByType(String type) {
        return carRepository.findByType(type)
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarDTO> getCarsByMinPower(int minPower) {
        return carRepository.findByMinPower(minPower)
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarDTO> getCarsWithAirCondition() {
        return carRepository.findByAirConditionTrue()
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public List<CarDTO> getCarsByTransmission(String transmission) {
        return carRepository.findByTransmission(transmission)
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    public CarDTO updateCar(Long carId, CarDTO dto) {
        Car existingCar = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        existingCar.setName(dto.getName());
        existingCar.setType(dto.getType());
        existingCar.setPower(dto.getPower());
        existingCar.setMaxSpeed(dto.getMaxSpeed());
        existingCar.setAcceleration(dto.getAcceleration());
        existingCar.setTransmission(dto.getTransmission());
        existingCar.setDoors(dto.getDoors());
        existingCar.setPassengers(dto.getPassengers());
        existingCar.setLuggage(dto.getLuggage());
        existingCar.setAirCondition(dto.isAirCondition());
        existingCar.setMinAge(dto.getMinAge());
        existingCar.setMainImage(dto.getMainImage());
        existingCar.setDescription(dto.getDescription());
        existingCar.setBrand(brand);

        existingCar.setThreeDModelUrl(dto.getThreeDModelUrl()); // NEW !

        Car updatedCar = carRepository.save(existingCar);
        return carMapper.toDto(updatedCar);
    }




    // Remove color from car
    public CarDTO removeColorFromCar(Long carId, Long colorId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Color color = colorRepository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        if (car.getColors().contains(color)) {
            car.getColors().remove(color);
            carRepository.save(car);
        }

        return carMapper.toDto(car);
    }

    // Get all colors for a specific car
    public List<ColorDTO> getColorsByCarId(Long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        return car.getColors()
                .stream()
                .map(color -> {
                    ColorDTO colorDTO = new ColorDTO();
                    colorDTO.setId(color.getId());
                    colorDTO.setName(color.getName());
                    colorDTO.setHexCode(color.getHexCode());
                    return colorDTO;
                })
                .toList();
    }

    // Get cars by color
    public List<CarDTO> getCarsByColorId(Long colorId) {
        Color color = colorRepository.findById(colorId)
                .orElseThrow(() -> new RuntimeException("Color not found"));

        return color.getCars()
                .stream()
                .map(carMapper::toDto)
                .toList();
    }

    // Get cars with multiple colors
    public List<CarDTO> getCarsWithMultipleColors() {
        List<Car> allCars = carRepository.findAll();
        return allCars.stream()
                .filter(car -> car.getColors() != null && car.getColors().size() > 1)
                .map(carMapper::toDto)
                .toList();
    }


    /////////////////////////////////////////////////////////////

    public List<BgImageDTO> getBgImagesForCar(Long carId) {
        return bgImageRepository.findByCarId(carId)
                .stream()
                .map(bg -> new BgImageDTO(bg.getId(), bg.getImageUrl(), carId, bg.getColor().getId()))
                .toList();
    }


}
