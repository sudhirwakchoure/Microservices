package com.foodapp.foodservices.food_services.controller;


import com.foodapp.foodservices.food_services.DTO.FoodItemDTO;
import com.foodapp.foodservices.food_services.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/food-items")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @PostMapping
    public ResponseEntity<FoodItemDTO> createFoodItem(@RequestBody FoodItemDTO foodItemDTO) {
        FoodItemDTO createdItem = foodItemService.createFoodItem(foodItemDTO);
        return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItemDTO> getFoodItemById(@PathVariable String id) {
        FoodItemDTO foodItemDTO = foodItemService.getFoodItemById(id);
        return ResponseEntity.ok(foodItemDTO);
    }

    @GetMapping
    public ResponseEntity<List<FoodItemDTO>> getAllFoodItems() {
        List<FoodItemDTO> foodItems = foodItemService.getAllFoodItems();
        return ResponseEntity.ok(foodItems);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<FoodItemDTO>> getFoodItemsByCategory(@PathVariable String categoryId) {
        List<FoodItemDTO> foodItems = foodItemService.getFoodItemsByCategory(categoryId);
        return ResponseEntity.ok(foodItems);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItemDTO>> getFoodItemsByRestaurant(@PathVariable String restaurantId) {
        List<FoodItemDTO> foodItems = foodItemService.getFoodItemsByRestaurant(restaurantId);
        return ResponseEntity.ok(foodItems);
    }

    @GetMapping("/type/{foodType}")
    public ResponseEntity<List<FoodItemDTO>> getFoodItemsByType(@PathVariable String foodType) {
        List<FoodItemDTO> foodItems = foodItemService.getFoodItemsByType(foodType);
        return ResponseEntity.ok(foodItems);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItemDTO> updateFoodItem(
            @PathVariable String id, @RequestBody FoodItemDTO foodItemDTO) {
        FoodItemDTO updatedItem = foodItemService.updateFoodItem(id, foodItemDTO);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodItem(@PathVariable String id) {
        foodItemService.deleteFoodItem(id);
        return ResponseEntity.noContent().build();
    }
}