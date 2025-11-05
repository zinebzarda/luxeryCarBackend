package com.rideLuxury.luxuryCars.brands;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BrandController {

    private final BrandService service;

//    ✅
    @PostMapping("/add")
    public BrandDTO add(@RequestBody BrandDTO dto) {
        return service.add(dto);
    }

    @GetMapping()
    public List<BrandDTO> getAll() {
        return service.getAll();
    }


    @GetMapping("/search")
    public List<BrandDTO> search(@RequestParam String keyword) {
        return service.search(keyword);
    }
    @GetMapping("/getBrandById/{id}")
    public BrandDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

}
