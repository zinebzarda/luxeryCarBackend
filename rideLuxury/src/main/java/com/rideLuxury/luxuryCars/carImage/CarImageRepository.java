package com.rideLuxury.luxuryCars.carImage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CarImageRepository extends JpaRepository<CarImage, Long> {
    @Query("SELECT i FROM CarImage i JOIN i.car c WHERE c.id = :carId")
    List<CarImage> findByCarId(@Param("carId") Long carId);
}