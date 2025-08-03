package com.example.week7_day1.Controller;


import com.example.week7_day1.API.ApiResponce;
import com.example.week7_day1.Model.Category;
import com.example.week7_day1.Serviace.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {


    private final CategoryService categoryService;

    @GetMapping("/getAllCategory")
    public ResponseEntity<?> getCategory()
    {

        return ResponseEntity.status(200).body(categoryService.getCategory());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category , Errors errors)
    {
        if(errors.hasErrors())
        {
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        }

        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponce("The category is add successfully"));





    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id , @Valid @RequestBody Category category , Errors errors)
    {

        if(errors.hasErrors())
        {
            return ResponseEntity.status(400).body( new ApiResponce( errors.getFieldError().getDefaultMessage()));

        }
        boolean isUpdate = categoryService.updateCategory(id ,category);

        if(isUpdate)
        {
            return ResponseEntity.status(200).body(new ApiResponce("The category is update successfully"));


        }
        return ResponseEntity.status(400).body(new ApiResponce("The Category Not found"));


    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id)
    {
        boolean isDelete = categoryService.deleteCategory(id);

        if(isDelete)
        {
            return ResponseEntity.status(200).body(new ApiResponce("The category is delete successfully"));


        }
        return ResponseEntity.status(400).body(new ApiResponce("The Category Not found"));



    }



}





