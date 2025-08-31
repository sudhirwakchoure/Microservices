package com.foodapp.foodservices.restaurant_services.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
public class RestaurantDto {

    private String id;
    private String name;
    private String address;
    private String phone;
    private List<String> images;
    private boolean open=false;
    private LocalTime openTime;
    private LocalTime closeTime;
    private String aboutRestaurant;
}
