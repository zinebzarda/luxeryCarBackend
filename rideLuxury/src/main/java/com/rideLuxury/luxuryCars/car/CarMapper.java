package com.rideLuxury.luxuryCars.car;

import com.rideLuxury.luxuryCars.brands.Brand;
import com.rideLuxury.luxuryCars.color.Color;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CarMapper {

    public Car toEntity(CarDTO dto, Brand brand, List<Color> colors) {
        if (dto == null) return null;

        Car car = new Car();
        car.setId(dto.getId());
        car.setName(dto.getName());
        car.setType(dto.getType());
        car.setPower(dto.getPower());
        car.setMaxSpeed(dto.getMaxSpeed());
        car.setAcceleration(dto.getAcceleration());
        car.setTransmission(dto.getTransmission());
        car.setDoors(dto.getDoors());
        car.setPassengers(dto.getPassengers());
        car.setLuggage(dto.getLuggage());
        car.setAirCondition(dto.isAirCondition());
        car.setMinAge(dto.getMinAge());
        car.setMainImage(dto.getMainImage());
        car.setDescription(dto.getDescription());
        car.setBrand(brand);
        if (colors != null) {
            car.setColors(colors);
        }
        return car;
    }

    public CarDTO toDto(Car entity) {
        if (entity == null) return null;

        CarDTO dto = new CarDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setType(entity.getType());
        dto.setPower(entity.getPower());
        dto.setMaxSpeed(entity.getMaxSpeed());
        dto.setAcceleration(entity.getAcceleration());
        dto.setTransmission(entity.getTransmission());
        dto.setDoors(entity.getDoors());
        dto.setPassengers(entity.getPassengers());
        dto.setLuggage(entity.getLuggage());
        dto.setAirCondition(entity.isAirCondition());
        dto.setMinAge(entity.getMinAge());
        dto.setMainImage(entity.getMainImage());
        dto.setDescription(entity.getDescription());
        if (entity.getBrand() != null) {
            dto.setBrandId(entity.getBrand().getId());
        }
        return dto;
    }
}
