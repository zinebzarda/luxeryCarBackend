package com.rideLuxury.luxuryCars.carImage;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cars/{carId}/images")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CarImageController {

    private final CarImageService service;

    /**
     * POST /api/cars/{carId}/images
     * Ajouter une image à une voiture
     * Le DTO peut inclure colorId pour associer l'image à une couleur
     */
    @PostMapping
    public CarImageDTO addImageToCar(
            @PathVariable Long carId,
            @RequestBody CarImageDTO dto
    ) {
        return service.addImageToCar(carId, dto);
    }

    /**
     * GET /api/cars/{carId}/images
     * Récupérer toutes les images d'une voiture
     * Chaque image inclut maintenant colorId et colorName
     */
    @GetMapping
    public List<CarImageDTO> getImagesByCar(@PathVariable Long carId) {
        return service.getImagesByCar(carId);
    }

    /**
     * NOUVEAU: GET /api/cars/{carId}/images/color/{colorId}
     * Récupérer les images d'une voiture pour une couleur spécifique
     */
    @GetMapping("/color/{colorId}")
    public List<CarImageDTO> getImagesByCarAndColor(
            @PathVariable Long carId,
            @PathVariable Long colorId
    ) {
        return service.getImagesByCarAndColor(carId, colorId);
    }

    /**
     * GET /api/cars/{carId}/images/{imageId}
     * Récupérer une image par ID
     */
    @GetMapping("/{imageId}")
    public CarImageDTO getImageById(@PathVariable Long imageId) {
        return service.getImageById(imageId);
    }

    /**
     * PUT /api/cars/{carId}/images/update/{imageId}
     * Mettre à jour une image (peut inclure colorId dans le DTO)
     */
    @PutMapping("/update/{imageId}")
    public CarImageDTO updateImage(
            @PathVariable Long imageId,
            @RequestBody CarImageDTO dto
    ) {
        return service.updateImage(imageId, dto);
    }

    /**
     * NOUVEAU: PATCH /api/cars/{carId}/images/{imageId}/color
     * Mettre à jour uniquement la couleur d'une image
     * @param colorId - ID de la couleur (null pour retirer la couleur)
     */
    @PatchMapping("/{imageId}/color")
    public CarImageDTO updateImageColor(
            @PathVariable Long imageId,
            @RequestParam(required = false) Long colorId
    ) {
        return service.updateImageColor(imageId, colorId);
    }
}