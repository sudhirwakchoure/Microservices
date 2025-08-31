package com.foodapp.foodservices.food_services.repository;

import com.foodapp.foodservices.food_services.entity.FoodItem;
import com.foodapp.foodservices.food_services.entity.FoodType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodItemRepository extends JpaRepository<FoodItem, String> {
    List<FoodItem> findByFoodCategoryId(String categoryId);
    List<FoodItem> findByRestaurantId(String restaurantId);
    List<FoodItem> findByFoodType(FoodType foodType);
}