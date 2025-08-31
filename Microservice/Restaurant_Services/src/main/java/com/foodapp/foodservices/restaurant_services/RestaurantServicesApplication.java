package com.foodapp.foodservices.restaurant_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RestaurantServicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantServicesApplication.class, args);
    }

}
