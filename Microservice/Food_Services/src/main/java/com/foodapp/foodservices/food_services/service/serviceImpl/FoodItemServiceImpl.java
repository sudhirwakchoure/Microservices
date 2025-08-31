package com.foodapp.foodservices.food_services.service.serviceImpl;


import com.foodapp.foodservices.food_services.DTO.FoodItemDTO;
import com.foodapp.foodservices.food_services.DTO.RestaurantDto;
import com.foodapp.foodservices.food_services.entity.FoodCategory;
import com.foodapp.foodservices.food_services.entity.FoodItem;
import com.foodapp.foodservices.food_services.entity.FoodType;
import com.foodapp.foodservices.food_services.exception.ResourceNotFoundException;
import com.foodapp.foodservices.food_services.repository.FoodCategoryRepository;
import com.foodapp.foodservices.food_services.repository.FoodItemRepository;
import com.foodapp.foodservices.food_services.service.FoodItemService;
import com.foodapp.foodservices.food_services.service.serviceImpl.External.RestaurantService;
import com.foodapp.foodservices.food_services.service.serviceImpl.External.RestaurantWebClientService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FoodItemServiceImpl implements FoodItemService {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private FoodCategoryRepository foodCategoryRepository;

    @Autowired
    private ModelMapper modelMapper;

   /* @Autowired
    private RestTemplate restTemplate;*/

    @Autowired
    private RestaurantService restaurantService;

/*
    @Autowired
    private WebClient webClient;
*/
    
    @Autowired
    RestaurantWebClientService restaurantWebClientService;



    @Override
    @Transactional
    public FoodItemDTO createFoodItem(FoodItemDTO foodItemDTO) {
        // 1. Generate ID first
        foodItemDTO.setId(UUID.randomUUID().toString());

        // 2. Verify category exists
        FoodCategory category = foodCategoryRepository.findById(foodItemDTO.getFoodCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("FoodCategory", "id", foodItemDTO.getFoodCategoryId()));

        // 3. Map DTO to Entity
        FoodItem foodItem = modelMapper.map(foodItemDTO, FoodItem.class);

        // 4. Set the category reference (important for JPA relationship)
        foodItem.setFoodCategory(category);

        // 5. Set default values if needed
        if(foodItem.getFoodType() == null) {
            foodItem.setFoodType(FoodType.VEG); // Default value
        }
        if(foodItem.getQuantity() < 0) {
            foodItem.setQuantity(0); // Prevent negative quantities
        }

        // 6. Save the entity
        FoodItem savedItem = foodItemRepository.save(foodItem);

        // 7. Map back to DTO
        FoodItemDTO savedItemDTO = modelMapper.map(savedItem, FoodItemDTO.class);

        // 8. Set the category reference in DTO (optional)
        if(savedItem.getFoodCategory() != null) {
            savedItemDTO.setFoodCategoryId(savedItem.getFoodCategory().getId());
        }

        return savedItemDTO;
    }

    //This is rest template
   /* @Override
    public FoodItemDTO getFoodItemById(String id) {
        // 1. Fetch food item from repository
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));

        // 2. Map to DTO
        FoodItemDTO foodItemDTO = modelMapper.map(foodItem, FoodItemDTO.class);

        // done using rest template
            RestaurantDto restaurantDto = restTemplate.getForObject(
                    "http://localhost:9091/api/v1/restaurants/" + foodItem.getRestaurantId(),
                    RestaurantDto.class
            );
            foodItemDTO.setRestaurant(restaurantDto);

        return foodItemDTO;
    }*/


    //this is feign client
   /* @Override
    public FoodItemDTO getFoodItemById(String id) {
        // 1. Fetch food item from repository
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));

        // 2. Map to DTO
        FoodItemDTO foodItemDTO = modelMapper.map(foodItem, FoodItemDTO.class);

         // done using rest template
        *//* RestaurantDto restaurantDto = restTemplate.getForObject(
                "http://localhost:9091/api/v1/restaurants/" + foodItem.getRestaurantId(),
                RestaurantDto.class
        );*//*

        RestaurantDto restaurantDto = restaurantService.getRestaurantById(foodItem.getRestaurantId());

        foodItemDTO.setRestaurant(restaurantDto);

        return foodItemDTO;
    }*/


    //this is web client
   /* @Override
    public FoodItemDTO getFoodItemById(String id) {
        // 1. Fetch food item from repository
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));

        // 2. Map to DTO
        FoodItemDTO foodItemDTO = modelMapper.map(foodItem, FoodItemDTO.class);

         // done using rest template
        *//* RestaurantDto restaurantDto = restTemplate.getForObject(
                "http://localhost:9091/api/v1/restaurants/" + foodItem.getRestaurantId(),
                RestaurantDto.class
        );*//*


        // using the feign client
     *//*   RestaurantDto restaurantDto = restaurantService.getRestaurantById(foodItem.getRestaurantId());*//*

        RestaurantDto restaurantDto = webClient
                .get()
                .uri("api/v1/restaurants/{id}", foodItem.getRestaurantId())
                .retrieve()
                .bodyToMono(RestaurantDto.class)
                .block();


        foodItemDTO.setRestaurant(restaurantDto);

        return foodItemDTO;
    }*/

    @Override
    public FoodItemDTO getFoodItemById(String id) {
        // 1. Fetch food item from repository
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));

        // 2. Map to DTO
        FoodItemDTO foodItemDTO = modelMapper.map(foodItem, FoodItemDTO.class);

        // done using rest template
        /* RestaurantDto restaurantDto = restTemplate.getForObject(
                "http://localhost:9091/api/v1/restaurants/" + foodItem.getRestaurantId(),
                RestaurantDto.class
        );*/


        // using the feign client
        /*   RestaurantDto restaurantDto = restaurantService.getRestaurantById(foodItem.getRestaurantId());*/

        RestaurantDto restaurantDto = restaurantWebClientService.getRestaurantById(foodItem.getRestaurantId());
        foodItemDTO.setRestaurant(restaurantDto);

        return foodItemDTO;
    }


    @Override
    public List<FoodItemDTO> getAllFoodItems() {
        List<FoodItem> foodItems = foodItemRepository.findAll();
        return foodItems.stream()
                .map(item -> modelMapper.map(item, FoodItemDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FoodItemDTO> getFoodItemsByCategory(String categoryId) {
        List<FoodItem> foodItems = foodItemRepository.findByFoodCategoryId(categoryId);
        return foodItems.stream()
                .map(item -> modelMapper.map(item, FoodItemDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FoodItemDTO> getFoodItemsByRestaurant(String restaurantId) {
        List<FoodItem> foodItems = foodItemRepository.findByRestaurantId(restaurantId);
        return foodItems.stream()
                .map(item -> modelMapper.map(item, FoodItemDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FoodItemDTO> getFoodItemsByType(String foodType) {
        FoodType type = FoodType.valueOf(foodType.toUpperCase());
        List<FoodItem> foodItems = foodItemRepository.findByFoodType(type);
        return foodItems.stream()
                .map(item -> modelMapper.map(item, FoodItemDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public FoodItemDTO updateFoodItem(String id, FoodItemDTO foodItemDTO) {
        FoodItem existingItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));

        existingItem.setTitle(foodItemDTO.getTitle());
        existingItem.setDescription(foodItemDTO.getDescription());
        existingItem.setQuantity(foodItemDTO.getQuantity());
        existingItem.setOutOfStock(foodItemDTO.isOutOfStock());
        existingItem.setFoodType(foodItemDTO.getFoodType());

        FoodItem updatedItem = foodItemRepository.save(existingItem);
        return modelMapper.map(updatedItem, FoodItemDTO.class);
    }

    @Override
    public void deleteFoodItem(String id) {
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", id));
        foodItemRepository.delete(foodItem);
    }
}