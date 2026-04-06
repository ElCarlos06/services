package org.example.services.modules.brands;


import org.example.services.kernel.ApiResponse;
import org.example.services.modules.brands.dtos.BasicBrandDataDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tiendita-api/brands")
public class BrandController {
    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse> findAllBrands() {
        return brandService.findAllBrands();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> findBrandById(@PathVariable Long id) {
        return brandService.findBrandById(id);
    }

    @PostMapping("/")
    public ResponseEntity<ApiResponse> saveBrand(@RequestBody BasicBrandDataDTO dto) {
        return brandService.saveBrand(dto);
    }

    @PutMapping("/")
    public ResponseEntity<ApiResponse> updateBrand(@RequestBody BasicBrandDataDTO dto) {
        return brandService.updateBrand(dto);
    }

    @DeleteMapping()
    public ResponseEntity<ApiResponse> delateBrand(@RequestBody BasicBrandDataDTO dto) {
        return brandService.delateBrand(dto);
    }


}