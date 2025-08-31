package com.foodapp.foodservices.restaurant_services.service.serviceImpl;



import com.foodapp.foodservices.restaurant_services.DTO.RestaurantDto;
import com.foodapp.foodservices.restaurant_services.Exception.ResourceNotFoundException;
import com.foodapp.foodservices.restaurant_services.entity.Restaurant;
import com.foodapp.foodservices.restaurant_services.repository.RestaurantRepository;
import com.foodapp.foodservices.restaurant_services.service.RestaurantService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public RestaurantDto createRestaurant(RestaurantDto restaurantDto) {
        // Generate ID first
        String id = UUID.randomUUID().toString();

        // Set ID to DTO
        restaurantDto.setId(id);

        // Create entity and copy properties
        Restaurant restaurant = new Restaurant();
        BeanUtils.copyProperties(restaurantDto, restaurant);

        // Save entity
        Restaurant saved = restaurantRepository.save(restaurant);

        // Update DTO with any additional fields that might have been set during save
        BeanUtils.copyProperties(saved, restaurantDto);

        return restaurantDto;
    }
    @Override
    public RestaurantDto getRestaurantById(String id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
        RestaurantDto dto = new RestaurantDto();
        BeanUtils.copyProperties(restaurant, dto);
        return dto;
    }

    @Override
    public List<RestaurantDto> getAllRestaurants() {
        return restaurantRepository.findAll().stream().map(r -> {
            RestaurantDto dto = new RestaurantDto();
            BeanUtils.copyProperties(r, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public RestaurantDto updateRestaurant(String id, RestaurantDto restaurantDto) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
        BeanUtils.copyProperties(restaurantDto, restaurant);
        Restaurant updated = restaurantRepository.save(restaurant);
        RestaurantDto dto = new RestaurantDto();
        BeanUtils.copyProperties(updated, dto);
        return dto;
    }

    @Override
    public void deleteRestaurant(String id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
        restaurantRepository.delete(restaurant);
    }
}

