package com.foodapp.foodservices.food_services.repository;

import com.foodapp.foodservices.food_services.entity.FoodCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodCategoryRepository extends JpaRepository<FoodCategory, String> {
}