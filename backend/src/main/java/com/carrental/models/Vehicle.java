package com.carrental.models;

import com.carrental.patterns.state.VehicleState;
import java.time.LocalDate;

/**
 * Clase base abstracta para todos los vehículos
 */
public abstract class Vehicle {
    private String id;
    private String brand;
    private String model;
    private int year;
    private String color;
    private String licensePlate;
    private VehicleState state;
    private double basePrice;
    private int mileage;
    private String currentLocation;
    private String imageUrl;
    
    public Vehicle(String id, String brand, String model, int year, String color, String licensePlate) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.licensePlate = licensePlate;
        this.mileage = 0;
        this.currentLocation = "Central Office";
        this.imageUrl = "";
    }
    
    // Métodos abstractos que cada tipo de vehículo debe implementar
    public abstract String getCategory();
    public abstract double getDailyRate();
    public abstract String getFeatures();
    public abstract int getPassengerCapacity();
    public abstract String getInsuranceLevel();
    
    // Método para calcular el costo total de la renta
    public double calculateRentalCost(int days) {
        return getDailyRate() * days;
    }
    
    // Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    
    public VehicleState getState() { return state; }
    public void setState(VehicleState state) { this.state = state; }
    
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
    
    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }
    
    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    @Override
    public String toString() {
        return String.format("%s %s %s (%d) - %s", 
            getCategory(), brand, model, year, licensePlate);
    }
}
