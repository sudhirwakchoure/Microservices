package com.foodapp.foodservices.food_services.service.serviceImpl.External;

import com.foodapp.foodservices.food_services.DTO.RestaurantDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class RestaurantWebClientService {

    @Autowired
    WebClient webClient;


    public RestaurantDto getRestaurantById(String id) {

        RestaurantDto restaurantDto = webClient
                .get()
                .uri("api/v1/restaurants/{id}", id)
                .retrieve()
                .bodyToMono(RestaurantDto.class)
                .block();

        return restaurantDto;
    }

    //get all
    public List<RestaurantDto> getAllRestaurants() {
        return webClient
                .get()
                .uri("api/v1/restaurants/")
                .retrieve()
                .bodyToFlux(RestaurantDto.class)
                .collectList()
                .block();
    }

    // post
    public RestaurantDto createRestaurant(RestaurantDto restaurantDto) {
        return webClient.post()
                 .uri("api/v1/restaurants")
                 .bodyValue(restaurantDto)
                 .retrieve()
                 .bodyToMono(RestaurantDto.class)
                 .block();

    }

    //non blocking

    public  Mono<RestaurantDto> getRestById(String id) {
        return webClient.get()
                .uri("api/v1/restaurants", id)
                .retrieve()
                .bodyToMono(RestaurantDto.class);
    }

    //non blocking get all api
    public Flux<RestaurantDto> getAllRestaurantsFlux() {
        return webClient.get()
                .uri("api/v1/restaurants")
                .retrieve()
                .bodyToFlux(RestaurantDto.class);
    }
}
