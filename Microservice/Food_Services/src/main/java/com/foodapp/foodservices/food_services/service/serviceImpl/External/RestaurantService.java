package com.foodapp.foodservices.food_services.service.serviceImpl.External;

import com.foodapp.foodservices.food_services.DTO.RestaurantDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "restaurant-service", url = "http://localhost:9091/")
public interface RestaurantService {

    @GetMapping("/api/v1/restaurants/{id}")
    RestaurantDto getRestaurantById(@PathVariable("id") String restaurantId);

    @GetMapping("/api/v1/restaurants")
    List<RestaurantDto> getAllRestaurants();

    @PostMapping("/api/v1/restaurants")
    RestaurantDto createRestaurant(@RequestBody RestaurantDto restaurantDto);

    @DeleteMapping("/api/v1/restaurants/{id}")
    void deleteRestaurant(@PathVariable("id") String restaurantId);
}
