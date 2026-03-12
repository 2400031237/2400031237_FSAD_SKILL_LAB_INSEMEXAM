package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    // Add Restaurant (POST)
    public String addRestaurant(Restaurant restaurant) {
        Optional<Restaurant> existing = restaurantRepository.findById(restaurant.getRestaurantId());
        if (existing.isPresent()) {
            return "Restaurant with ID " + restaurant.getRestaurantId() + " already exists!";
        }
        restaurantRepository.save(restaurant);
        return "Restaurant Added Successfully with ID: " + restaurant.getRestaurantId();
    }

    // Get All Restaurants (GET)
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // Get Restaurant by ID (GET)
    public Restaurant getRestaurantById(int id) {
        return restaurantRepository.findById(id).orElse(null);
    }
}
