package org.example.services.modules.discounts;

import org.example.services.kernel.ApiResponse;
import org.example.services.modules.brands.dtos.BasicBrandDataDTO;
import org.example.services.modules.discounts.dtos.BasicDiscountDataDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tiendita-api/discount")
public class DiscountController {
    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> findAllDiscounts(){
        return discountService.findAllDiscount();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> findDiscountById(@PathVariable("id") Long id){
        return discountService.findDiscountById(id);
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> saveDiscount(@RequestBody BasicDiscountDataDTO dto){
        return discountService.saveDiscount(dto);
    }

    @PutMapping("")
    public ResponseEntity<ApiResponse> updateDiscount(@RequestBody BasicDiscountDataDTO dto){
        return discountService.updateDisconut(dto);
    }

    @PutMapping("/change-status")
    public ResponseEntity<ApiResponse>  changeDiscountStatus(@RequestBody BasicDiscountDataDTO dto){
        return discountService.changeDiscountStatus(dto);
    }

    @DeleteMapping("")
    public ResponseEntity<ApiResponse> delateDiscount(@RequestBody BasicDiscountDataDTO dto){
        return discountService.dalateDiscount(dto);
    }



}
