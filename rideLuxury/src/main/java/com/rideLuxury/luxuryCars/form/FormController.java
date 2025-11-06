package com.rideLuxury.luxuryCars.form;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/forms")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FormController {

    private final FormService service;

    // ✅ Créer un formulaire et l’associer à une voiture (carId dans le path)
    @PostMapping("/create/{carId}")
    public FormDTO createFormWithCar(
            @PathVariable Long carId,
            @RequestBody FormDTO dto
    ) throws IOException {
        return service.createFormWithCar(carId, dto);
    }

    // ✅ Récupérer tous les formulaires
    @GetMapping
    public List<FormDTO> getAll() {
        return service.getAll();
    }
}
