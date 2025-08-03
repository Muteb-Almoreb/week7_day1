package com.example.week7_day1.Controller;

import com.example.week7_day1.API.ApiResponce;
import com.example.week7_day1.Model.Merchant;
import com.example.week7_day1.Serviace.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {




    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants() {
        return ResponseEntity.status(200).body(merchantService.getAllMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponce("Merchant added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable Integer id, @Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        boolean isUpdated = merchantService.updateMerchant(id, merchant);
        if (isUpdated)
            return ResponseEntity.status(200).body(new ApiResponce("Merchant updated successfully"));

        return ResponseEntity.status(400).body(new ApiResponce("Merchant not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id) {
        boolean isDeleted = merchantService.deleteMerchant(id);
        if (isDeleted)
            return ResponseEntity.status(200).body(new ApiResponce("Merchant deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponce("Merchant not found"));
    }


    @PutMapping("/apply-discount/{merchantId}/{productId}")
    public ResponseEntity<?> applyDiscount(
            @PathVariable Integer merchantId,
            @PathVariable Integer productId,
            @RequestParam double discount) {

        String message = merchantService.applyDiscount(merchantId, productId, discount);
        if (message.startsWith("Discount applied")) {
            return ResponseEntity.status(200).body(new ApiResponce(message));
        }
        return ResponseEntity.status(400).body(new ApiResponce(message));
    }
}
