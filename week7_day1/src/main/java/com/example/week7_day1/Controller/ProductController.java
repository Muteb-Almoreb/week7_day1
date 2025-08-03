package com.example.week7_day1.Controller;


import com.example.week7_day1.API.ApiResponce;
import com.example.week7_day1.Model.Product;
import com.example.week7_day1.Serviace.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts() {
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponce("Product added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        boolean isUpdated = productService.updateProduct(id, product);
        if (isUpdated)
            return ResponseEntity.status(200).body(new ApiResponce("Product updated successfully"));

        return ResponseEntity.status(400).body(new ApiResponce("Product not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id) {
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted)
            return ResponseEntity.status(200).body(new ApiResponce("Product deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponce("Product not found"));
    }


    @GetMapping("/top-selling")
    public ResponseEntity<?> getTopSellingProduct() {
        Product topProduct = productService.getTopSellingProduct();
        if (topProduct == null)
            return ResponseEntity.status(404).body(new ApiResponce("No products found"));
        return ResponseEntity.ok(topProduct);
    }

    @GetMapping("/below-price/{price}")
    public ResponseEntity<List<Product>> getProductsBelowPrice(@PathVariable double price) {
        return ResponseEntity.ok(productService.getProductsBelowPrice(price));
    }
}

