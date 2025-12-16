package com.rideLuxury.luxuryCars.carImage;

import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarRepository;
import com.rideLuxury.luxuryCars.color.Color;
import com.rideLuxury.luxuryCars.color.ColorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarImageService {

    private final CarImageRepository carImageRepository;
    private final CarRepository carRepository;
    private final ColorRepository colorRepository;
    private final CarImageMapper carImageMapper;

    /**
     * Récupérer toutes les images d'une voiture
     */
    public List<CarImageDTO> getImagesByCar(Long carId) {
        List<CarImage> images = carImageRepository.findByCarId(carId);
        return images.stream()
                .map(carImageMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les images d'une voiture pour une couleur spécifique
     */
    public List<CarImageDTO> getImagesByCarAndColor(Long carId, Long colorId) {
        List<CarImage> images = carImageRepository.findByCarIdAndColorId(carId, colorId);
        return images.stream()
                .map(carImageMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Récupérer les images sans couleur assignée
     */
    public List<CarImageDTO> getImagesWithNoColor(Long carId) {
        List<CarImage> images = carImageRepository.findByCarIdWithNoColor(carId);
        return images.stream()
                .map(carImageMapper::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Ajouter une image à une voiture (avec ou sans couleur)
     */
    @Transactional
    public CarImageDTO addImageToCar(Long carId, CarImageDTO imageDTO) {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + carId));

        CarImage carImage = carImageMapper.toEntity(imageDTO);

        if (imageDTO.getColorId() != null) {
            Color color = colorRepository.findById(imageDTO.getColorId())
                    .orElseThrow(() -> new RuntimeException("Color not found with id: " + imageDTO.getColorId()));
            carImage.setColor(color);
        }

        car.getImages().add(carImage);
        carRepository.save(car);

        return carImageMapper.toDTO(carImage);
    }


    /**
     * Mettre à jour la couleur d'une image
     */
    @Transactional
    public CarImageDTO updateImageColor(Long imageId, Long colorId) {
        CarImage carImage = carImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found with id: " + imageId));

        if (colorId != null) {
            Color color = colorRepository.findById(colorId)
                    .orElseThrow(() -> new RuntimeException("Color not found with id: " + colorId));
            carImage.setColor(color);
        } else {
            carImage.setColor(null);
        }

        CarImage updated = carImageRepository.save(carImage);
        return carImageMapper.toDTO(updated);
    }

    /**
     * Supprimer une image
     */
    @Transactional
    public void deleteImage(Long imageId) {
        carImageRepository.deleteById(imageId);
    }

    /**
     * Récupérer une image par ID
     */
    public CarImageDTO getImageById(Long imageId) {
        CarImage image = carImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found with id: " + imageId));
        return carImageMapper.toDTO(image);
    }

    /**
     * Mettre à jour une image
     */
    @Transactional
    public CarImageDTO updateImage(Long imageId, CarImageDTO imageDTO) {
        CarImage existing = carImageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found with id: " + imageId));

        existing.setImageUrl(imageDTO.getImageUrl());
        existing.setAltText(imageDTO.getAltText());

        CarImage updated = carImageRepository.save(existing);
        return carImageMapper.toDTO(updated);
    }
}
