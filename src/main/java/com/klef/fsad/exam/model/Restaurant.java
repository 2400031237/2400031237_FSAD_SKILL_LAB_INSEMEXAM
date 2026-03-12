package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @Column(name = "restaurant_id", nullable = false)
    private int restaurantId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    @Column(name = "location")
    private String location;

    @Column(name = "cuisine_type")
    private String cuisineType;

    @Column(name = "contact_number")
    private String contactNumber;

    // Default constructor
    public Restaurant() {}

    // Parameterized constructor
    public Restaurant(int restaurantId, String name, LocalDate date, String status,
                      String location, String cuisineType, String contactNumber) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisineType = cuisineType;
        this.contactNumber = contactNumber;
    }

    // Getters and Setters
    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "restaurantId=" + restaurantId +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", location='" + location + '\'' +
                ", cuisineType='" + cuisineType + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}
