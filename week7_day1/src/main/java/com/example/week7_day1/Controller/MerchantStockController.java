package com.example.week7_day1.Controller;


import com.example.week7_day1.API.ApiResponce;
import com.example.week7_day1.Model.MerchantStock;
import com.example.week7_day1.Serviace.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {


    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(merchantStockService.getAllMerchantStock());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.badRequest().body(new ApiResponce(errors.getFieldError().getDefaultMessage()));
        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.ok(new ApiResponce("MerchantStock added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.badRequest().body(new ApiResponce(errors.getFieldError().getDefaultMessage()));
        boolean updated = merchantStockService.updateMerchantStock(id, merchantStock);
        if (updated)
            return ResponseEntity.ok(new ApiResponce("MerchantStock updated successfully"));
        return ResponseEntity.badRequest().body(new ApiResponce("MerchantStock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        boolean deleted = merchantStockService.deleteMerchantStock(id);
        if (deleted)
            return ResponseEntity.ok(new ApiResponce("MerchantStock deleted successfully"));
        return ResponseEntity.badRequest().body(new ApiResponce("MerchantStock not found"));
    }
}

