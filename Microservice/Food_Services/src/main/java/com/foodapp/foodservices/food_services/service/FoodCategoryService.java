package com.foodapp.foodservices.food_services.service;

import com.foodapp.foodservices.food_services.DTO.FoodCategoryDTO;
import java.util.List;

public interface FoodCategoryService {
    FoodCategoryDTO createCategory(FoodCategoryDTO foodCategoryDTO);
    FoodCategoryDTO getCategoryById(String id);
    List<FoodCategoryDTO> getAllCategories();
    FoodCategoryDTO updateCategory(String id, FoodCategoryDTO foodCategoryDTO);
    void deleteCategory(String id);
}