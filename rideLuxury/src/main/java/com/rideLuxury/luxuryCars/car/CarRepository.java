package com.rideLuxury.luxuryCars.car;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrandId(Long brandId);

    List<Car> findByNameContainingIgnoreCase(String keyword);

    List<Car> findByType(String type);

    @Query("SELECT c FROM Car c WHERE c.power >= :minPower")
    List<Car> findByMinPower(@Param("minPower") int minPower);

    List<Car> findByAirConditionTrue();

    List<Car> findByTransmission(String transmission);

}



