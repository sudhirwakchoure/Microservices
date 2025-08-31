package com.foodapp.foodservices.food_services.service;

import com.foodapp.foodservices.food_services.DTO.FoodItemDTO;
import java.util.List;

public interface FoodItemService {
    FoodItemDTO createFoodItem(FoodItemDTO foodItemDTO);
    FoodItemDTO getFoodItemById(String id);
    List<FoodItemDTO> getAllFoodItems();
    List<FoodItemDTO> getFoodItemsByCategory(String categoryId);
    List<FoodItemDTO> getFoodItemsByRestaurant(String restaurantId);
    List<FoodItemDTO> getFoodItemsByType(String foodType);
    FoodItemDTO updateFoodItem(String id, FoodItemDTO foodItemDTO);
    void deleteFoodItem(String id);
}