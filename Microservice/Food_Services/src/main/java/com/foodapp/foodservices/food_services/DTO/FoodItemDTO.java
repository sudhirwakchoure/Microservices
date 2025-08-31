package com.foodapp.foodservices.food_services.DTO;

import com.foodapp.foodservices.food_services.entity.FoodType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FoodItemDTO {
    private String id;
    private String title;
    private String description;
    private int quantity;
    private boolean outOfStock;
    private FoodType foodType;
    private String foodCategoryId;      // Reference to category ID
    private FoodCategoryDTO foodCategory; // Full category DTO
    private String restaurantId;        // Reference to restaurant ID
    private RestaurantDto restaurant;    // Full restaurant DTO
}

