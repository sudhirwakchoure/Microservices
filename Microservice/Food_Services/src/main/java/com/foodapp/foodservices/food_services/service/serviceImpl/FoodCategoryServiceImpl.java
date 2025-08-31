package com.foodapp.foodservices.food_services.service.serviceImpl;

import com.foodapp.foodservices.food_services.DTO.FoodCategoryDTO;
import com.foodapp.foodservices.food_services.entity.FoodCategory;
import com.foodapp.foodservices.food_services.exception.ResourceNotFoundException;
import com.foodapp.foodservices.food_services.repository.FoodCategoryRepository;
import com.foodapp.foodservices.food_services.service.FoodCategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FoodCategoryServiceImpl implements FoodCategoryService {

    @Autowired
    private FoodCategoryRepository foodCategoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public FoodCategoryDTO createCategory(FoodCategoryDTO foodCategoryDTO) {
        // Generate a new UUID for the category
        String categoryId = UUID.randomUUID().toString();
        foodCategoryDTO.setId(categoryId);

        // Map DTO to Entity
        FoodCategory foodCategory = modelMapper.map(foodCategoryDTO, FoodCategory.class);

        // Initialize the foodItems list if it's null to avoid NPE
        if(foodCategory.getFoodItems() == null) {
            foodCategory.setFoodItems(new ArrayList<>());
        }

        // Save the entity
        FoodCategory savedCategory = foodCategoryRepository.save(foodCategory);

        // Map the saved entity back to DTO
        FoodCategoryDTO savedCategoryDTO = modelMapper.map(savedCategory, FoodCategoryDTO.class);

        return savedCategoryDTO;
    }

    @Override
    public FoodCategoryDTO getCategoryById(String id) {
        FoodCategory foodCategory = foodCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodCategory", "id", id));
        return modelMapper.map(foodCategory, FoodCategoryDTO.class);
    }

    @Override
    public List<FoodCategoryDTO> getAllCategories() {
        List<FoodCategory> categories = foodCategoryRepository.findAll();
        return categories.stream()
                .map(category -> modelMapper.map(category, FoodCategoryDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public FoodCategoryDTO updateCategory(String id, FoodCategoryDTO foodCategoryDTO) {
        FoodCategory existingCategory = foodCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodCategory", "id", id));

        existingCategory.setName(foodCategoryDTO.getName());
        existingCategory.setDescription(foodCategoryDTO.getDescription());

        FoodCategory updatedCategory = foodCategoryRepository.save(existingCategory);
        return modelMapper.map(updatedCategory, FoodCategoryDTO.class);
    }

    @Override
    public void deleteCategory(String id) {
        FoodCategory foodCategory = foodCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodCategory", "id", id));
        foodCategoryRepository.delete(foodCategory);
    }
}