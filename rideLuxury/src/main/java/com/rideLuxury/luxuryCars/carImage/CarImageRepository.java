package com.rideLuxury.luxuryCars.carImage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface CarImageRepository extends JpaRepository<CarImage, Long> {

    // Récupérer toutes les images d'une voiture
    @Query("SELECT ci FROM CarImage ci WHERE ci IN " +
            "(SELECT img FROM Car c JOIN c.images img WHERE c.id = :carId)")
    List<CarImage> findByCarId(@Param("carId") Long carId);

    // Récupérer les images d'une voiture pour une couleur spécifique
    @Query("SELECT ci FROM CarImage ci WHERE ci IN " +
            "(SELECT img FROM Car c JOIN c.images img WHERE c.id = :carId) " +
            "AND ci.color.id = :colorId")
    List<CarImage> findByCarIdAndColorId(@Param("carId") Long carId,
                                         @Param("colorId") Long colorId);

    // Récupérer les images d'une voiture sans couleur assignée
    @Query("SELECT ci FROM CarImage ci WHERE ci IN " +
            "(SELECT img FROM Car c JOIN c.images img WHERE c.id = :carId) " +
            "AND ci.color IS NULL")
    List<CarImage> findByCarIdWithNoColor(@Param("carId") Long carId);
}