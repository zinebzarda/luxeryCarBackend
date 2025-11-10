package com.rideLuxury.luxuryCars.bgImage;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BgImageRepository extends JpaRepository<BgImage, Long> {
    List<BgImage> findByCarId(Long carId);
    List<BgImage> findByColorId(Long colorId);
    BgImage findByCarIdAndColorId(Long carId, Long colorId);
}
