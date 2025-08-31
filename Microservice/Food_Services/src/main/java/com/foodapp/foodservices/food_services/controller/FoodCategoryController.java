package com.foodapp.foodservices.food_services.controller;

import com.foodapp.foodservices.food_services.DTO.FoodCategoryDTO;
import com.foodapp.foodservices.food_services.service.FoodCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class FoodCategoryController {

    @Autowired
    private FoodCategoryService foodCategoryService;

    @PostMapping
    public ResponseEntity<FoodCategoryDTO> createCategory(@RequestBody FoodCategoryDTO foodCategoryDTO) {
        FoodCategoryDTO createdCategory = foodCategoryService.createCategory(foodCategoryDTO);
        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodCategoryDTO> getCategoryById(@PathVariable String id) {
        FoodCategoryDTO foodCategoryDTO = foodCategoryService.getCategoryById(id);
        return ResponseEntity.ok(foodCategoryDTO);
    }

    @GetMapping
    public ResponseEntity<List<FoodCategoryDTO>> getAllCategories() {
        List<FoodCategoryDTO> categories = foodCategoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodCategoryDTO> updateCategory(
            @PathVariable String id, @RequestBody FoodCategoryDTO foodCategoryDTO) {
        FoodCategoryDTO updatedCategory = foodCategoryService.updateCategory(id, foodCategoryDTO);
        return ResponseEntity.ok(updatedCategory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String id) {
        foodCategoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}