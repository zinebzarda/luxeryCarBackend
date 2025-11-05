package com.rideLuxury.luxuryCars.brandImage;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BrandImageRepository extends JpaRepository<BrandImage, Long> {

    List<BrandImage> findByBrandId(Long brandId);
}

