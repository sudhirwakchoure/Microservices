package com.foodapp.foodservices.restaurant_services.service;


import com.foodapp.foodservices.restaurant_services.DTO.RestaurantDto;

import java.util.List;

public interface RestaurantService {

    RestaurantDto createRestaurant(RestaurantDto restaurantDto);

    RestaurantDto getRestaurantById(String id);

    List<RestaurantDto> getAllRestaurants();

    RestaurantDto updateRestaurant(String id, RestaurantDto restaurantDto);

    void deleteRestaurant(String id);
}

