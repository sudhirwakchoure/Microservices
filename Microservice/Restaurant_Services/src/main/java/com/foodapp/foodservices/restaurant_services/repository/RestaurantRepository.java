package com.foodapp.foodservices.restaurant_services.repository;


import com.foodapp.foodservices.restaurant_services.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, String> {
}
