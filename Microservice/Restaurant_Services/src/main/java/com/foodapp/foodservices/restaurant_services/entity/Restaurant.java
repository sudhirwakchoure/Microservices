package com.foodapp.foodservices.restaurant_services.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "restaurant")
public class Restaurant {

    @Id
    private String id;

    private String name;

    private String address;

    private String phone;

    @ElementCollection
    private List<String> images;

    private boolean open=false;

    private LocalTime openTime;

    private LocalTime closeTime;

    @Lob
    private String aboutRestaurant;

}
